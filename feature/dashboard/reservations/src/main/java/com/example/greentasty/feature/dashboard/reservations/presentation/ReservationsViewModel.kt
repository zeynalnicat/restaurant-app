package com.example.greentasty.feature.dashboard.reservations.presentation

import android.annotation.SuppressLint
import android.graphics.Bitmap
import android.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.core.graphics.set
import androidx.lifecycle.viewModelScope
import com.example.greentasty.core.common.AuthenticationRole
import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.core.common.UiText
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.core.common.ui
import com.example.greentasty.core.database.SessionManager
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationStatus
import com.example.greentasty.feature.dashboard.reservations.domain.model.TimeSlotModel
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.CancelReservationUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.CreateOrderUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.CreateReservationUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.EditReservationUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.GenerateAnonymousFeedbackQrUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.GetAvailableTimesUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.GetOrderDetailUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.GetReservationsUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.GetTablesUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.GetWaiterReservationsUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.SaveUserReservationsLocallyUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.SaveWaiterReservationsLocallyUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.SearchCustomersUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.SearchDishUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.UpdateOrderUseCase
import com.example.greentasty.feature.dashboard.reservations.presentation.ReservationsContract.NewReservationForm
import com.example.greentasty.feature.dashboard.reservations.presentation.model.CustomerType
import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.qrcode.QRCodeWriter
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import org.koin.android.annotation.KoinViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.time.Duration.Companion.milliseconds

@KoinViewModel
class ReservationsViewModel(
    private val getReservationsUseCase: GetReservationsUseCase,
    private val getAvailableTimesUseCase: GetAvailableTimesUseCase,
    private val getTablesUseCase: GetTablesUseCase,
    private val searchCustomersUseCase: SearchCustomersUseCase,
    private val createReservationUseCase: CreateReservationUseCase,
    private val cancelReservationUseCase: CancelReservationUseCase,
    private val generateAnonymousFeedbackQrUseCase: GenerateAnonymousFeedbackQrUseCase,
    private val editReservationUseCase: EditReservationUseCase,
    private val createOrderUseCase: CreateOrderUseCase,
    private val searchDishUseCase: SearchDishUseCase,
    private val getOrderDetailUseCase: GetOrderDetailUseCase,
    private val updateOrderUseCase: UpdateOrderUseCase,
    private val saveReservationsLocallyUseCase: SaveUserReservationsLocallyUseCase,
    private val saveWaiterReservationsLocallyUseCase: SaveWaiterReservationsLocallyUseCase,
    private val getWaiterReservationsUseCase: GetWaiterReservationsUseCase,
    private val sessionManager: SessionManager,
) : BaseViewModel<ReservationsContract.State, ReservationsContract.Intent, ReservationsContract.Effect>(
    ReservationsContract.State(
        selectedDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date()),
    )
) {

    private var customerSearchJob: Job? = null

    init {
        observeRole()
        getAvailableTimes()
        getTables()
        getReservations()
    }

    override suspend fun handleIntent(intent: ReservationsContract.Intent) {
        when (intent) {
            is ReservationsContract.Intent.DateChanged -> {
                val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                val formattedDate = formatter.format(Date(intent.date))
                setState { copy(selectedDate = formattedDate) }
            }

            is ReservationsContract.Intent.TimeChanged -> {
                setState {
                    copy(selectedTimeSlot = if (selectedTimeSlot?.id == intent.slot?.id) null else intent.slot)
                }
            }

            is ReservationsContract.Intent.TableChanged -> {
                setState {
                    copy(selectedTable = if (selectedTable?.id == intent.table?.id) null else intent.table)
                }
            }

            is ReservationsContract.Intent.CloseOrder -> {
                val selectedReservation =
                    currentState.reservations.filterIsInstance<ReservationsContract.ReservationListItem.Waiter>()
                        .map { it.data }.find { it.reservationId == intent.reservationId }
                setState {
                    copy(
                        showCloseOrderSheet = true,
                        selectedForCloseOrder = selectedReservation
                    )
                }
            }

            ReservationsContract.Intent.CloseOrderSheetDismissed -> {
                setState {
                    copy(showCloseOrderSheet = false, selectedForCloseOrder = null)
                }
            }

            ReservationsContract.Intent.DismissQrDialog -> {
                setState { copy(showQrDialog = false, qrBitmap = null) }
            }

            is ReservationsContract.Intent.SwipeToClose -> {
                setState { copy(isLoading = true) }
                delay(500.milliseconds)
                // fake loading and delay to see animation
                setState { copy(showCloseOrderSheet = false, selectedForCloseOrder = null) }
                generateAnonymousFeedbackQr(intent.id)
            }

            ReservationsContract.Intent.SearchReservations -> {
                getReservations()
            }

            is ReservationsContract.Intent.CustomerTypeChanged -> {
                customerSearchJob?.cancel()
                setState {
                    copy(
                        newReservationForm = newReservationForm.copy(
                            customerType = intent.type,
                            customerSearchResults = emptyList(),
                        )
                    )
                }
            }

            is ReservationsContract.Intent.CustomerNameChanged -> {
                setState { copy(newReservationForm = newReservationForm.copy(customerName = intent.name)) }
                customerSearchJob?.cancel()
                if (intent.name.isBlank() || currentState.newReservationForm.customerType != CustomerType.EXISTING_CUSTOMER) {
                    setState {
                        copy(newReservationForm = newReservationForm.copy(customerSearchResults = emptyList()))
                    }
                    return
                }
                customerSearchJob = viewModelScope.launch {
                    delay(200.milliseconds)
                    searchCustomers(intent.name)
                }
            }

            is ReservationsContract.Intent.CustomerSuggestionSelected -> {
                customerSearchJob?.cancel()
                setState {
                    copy(
                        newReservationForm = newReservationForm.copy(
                            customerName = intent.name,
                            customerId = intent.id,
                            customerSearchResults = emptyList(),
                        )
                    )
                }
            }

            is ReservationsContract.Intent.GuestCountChanged -> {
                if (currentState.editedReservationModel != null) {
                    setState {
                        copy(
                            guestCount = intent.count
                        )
                    }
                    return
                }
                setState { copy(newReservationForm = newReservationForm.copy(guestCount = intent.count)) }
            }

            is ReservationsContract.Intent.FromTimeSelected -> {
                if (currentState.editedReservationModel != null) {
                    setState {
                        copy(
                            selectedTimeSlot = intent.slot
                        )
                    }
                    return
                }
                setState { copy(newReservationForm = newReservationForm.copy(selectedSlot = intent.slot)) }
            }

            is ReservationsContract.Intent.TableSelectedForNew -> {
                setState { copy(newReservationForm = newReservationForm.copy(selectedTable = intent.table)) }
            }

            ReservationsContract.Intent.OpenNewReservationSheet -> {
                setState {
                    copy(
                        showNewReservationSheet = true,
                        newReservationForm = NewReservationForm(
                            selectedSlot = selectedTimeSlot,
                            selectedTable = selectedTable,
                        )
                    )
                }
            }

            ReservationsContract.Intent.CloseNewReservationSheet -> {
                setState { copy(showNewReservationSheet = false) }
            }

            ReservationsContract.Intent.SubmitNewReservation -> {
                submitNewReservation()
            }

            ReservationsContract.Intent.Refresh -> {
                setState {
                    copy(
                        reservations = emptyList(),
                        hasLoadedReservations = false,
                        isLoading = false
                    )
                }
                getReservations()
            }

            is ReservationsContract.Intent.ReservationSelected -> Unit
            is ReservationsContract.Intent.GetReservationFeedback -> Unit

            is ReservationsContract.Intent.CancelReservation -> {
                cancelReservation(intent.reservationId)
            }

            is ReservationsContract.Intent.EditReservation -> {
                setState {
                    copy(
                        editedReservationModel = intent.reservation,
                        editReservationForm = editReservationForm.copy(
                            selectedDate = intent.reservation.displayDate,
                            selectedSlot = TimeSlotModel(
                                id = currentState.availableTimeSlots.find { it.to == intent.reservation.timeTo }?.id
                                    ?: "",
                                from = intent.reservation.timeFrom,
                                to = intent.reservation.timeTo,
                            ),
                            guestCount = intent.reservation.guests

                        ),
                    )
                }

            }

            ReservationsContract.Intent.CloseEditReservationSheet -> {
                setState {
                    copy(
                        editedReservationModel = null,
                        editReservationForm = editReservationForm.copy(
                            selectedDate = "",
                            selectedSlot = null,
                            guestCount = 2
                        )
                    )
                }
            }

            ReservationsContract.Intent.SubmitEditReservation -> {
                editReservation()
            }

            is ReservationsContract.Intent.EditReservationGuestCountChanged -> {
                setState {
                    copy(
                        editReservationForm = editReservationForm.copy(guestCount = intent.count)
                    )
                }
            }

            is ReservationsContract.Intent.EditReservationTimeSelected -> {
                setState {
                    copy(
                        editReservationForm = editReservationForm.copy(selectedSlot = intent.slot)
                    )
                }
            }

            is ReservationsContract.Intent.OpenOrderReservationSheet -> {

                setState {
                    copy(
                        orderForm = orderForm.copy(
                            reservationId = intent.reservation.reservationId,
                            waiterName = waiterName,
                            locationId = intent.reservation.locationId ?: "",
                            customerName = intent.reservation.displayName ?: ""
                        )
                    )
                }
            }

            is ReservationsContract.Intent.DishCountChanged -> {
                modifyDishQuantity(
                    intent.dishId,
                    intent.delta
                )
            }

            is ReservationsContract.Intent.DishSelected -> {
                val dish = currentState.orderForm.items.find { it.dishId == intent.dish.dishId }

                if (dish != null) {
                    setState {
                        copy(
                            orderForm = orderForm.copy(
                                items = currentState.orderForm.items.map {
                                    if (it == dish) it.copy(quantity = it.quantity + 1) else it
                                }
                            )
                        )
                    }
                    return
                }
                setState {
                    copy(
                        orderForm = orderForm.copy(
                            items = orderForm.items + intent.dish,
                            searchedDishes = emptyList(),
                            searchQuery = ""
                        )
                    )
                }
            }

            is ReservationsContract.Intent.SearchDish -> {

                setState {
                    copy(
                        orderForm = orderForm.copy(
                            searchQuery = intent.query,
                            searchedDishes = emptyList()
                        )
                    )
                }

                if (intent.query.isEmpty()) {
                    return
                }

                delay(
                    500.milliseconds
                )
                searchDish()
            }

            is ReservationsContract.Intent.DishRemoved -> {
                setState {
                    copy(
                        orderForm = orderForm.copy(
                            items = orderForm.items - intent.dish
                        )
                    )
                }
            }

            is ReservationsContract.Intent.DismissOrderSheet -> {
                setState {
                    copy(orderForm = ReservationsContract.OrderForm())
                }
            }

            is ReservationsContract.Intent.CreateOrder -> {
                createOrder()
            }

            is ReservationsContract.Intent.GetOrderDetail -> {
                setState {
                    copy(
                        orderForm = orderForm.copy(
                            reservationId = intent.reservationId,
                            waiterName = waiterName,
                            locationId = intent.locationId ?: "",
                            isEditAction = true
                        )
                    )
                }
                getOrderDetail(intent.reservationId, intent.locationId)
            }

            is ReservationsContract.Intent.UpdateOrder -> {
                updateOrder()
            }
        }
    }


    private fun getReservations() {
        viewModelScope.launch {
            setState { copy(isLoading = true) }
            val role = sessionManager.session.first().role
            if (role == AuthenticationRole.WAITER) fetchWaiterReservations()
            else fetchUserReservations()
        }
    }

    private suspend fun fetchWaiterReservations() {
        getWaiterReservationsUseCase(
            GetWaiterReservationsUseCase.Params(
                date = currentState.selectedDate,
                timeSlotId = currentState.selectedTimeSlot?.id,
                tableId = currentState.selectedTable?.id,
            )
        ).onSuccess { waiterList ->
            setState {
                copy(
                    lastSearchedDate = selectedDate,
                    lastSearchedTimeSlotId = selectedTimeSlot?.id,
                    reservations = waiterList.map {
                        ReservationsContract.ReservationListItem.Waiter(
                            it
                        )
                    },
                    hasLoadedReservations = true,
                    isLoading = false
                )

            }
            saveWaiterReservationsLocallyUseCase(
                SaveWaiterReservationsLocallyUseCase.Params(
                    waiterList
                )
            )
        }.onFailure {
            setState { copy(hasLoadedReservations = true, isLoading = false) }
            it.printStackTrace()
        }
    }

    private suspend fun fetchUserReservations() {
        getReservationsUseCase(Unit).onSuccess { userList ->
            setState {
                copy(
                    reservations = userList.map { ReservationsContract.ReservationListItem.User(it) },
                    hasLoadedReservations = true,
                    isLoading = false
                )
            }
            saveReservationsLocallyUseCase(SaveUserReservationsLocallyUseCase.Params(userList))
        }.onFailure {
            setState { copy(hasLoadedReservations = true, isLoading = false) }
            it.printStackTrace()
        }
    }

    private fun getAvailableTimes() {
        viewModelScope.launch {
            getAvailableTimesUseCase(Unit).onSuccess { times ->
                setState { copy(availableTimeSlots = times) }
            }.onFailure { it.printStackTrace() }
        }
    }

    private fun getTables() {
        viewModelScope.launch {
            val locationId = sessionManager.session
                .map { it.waiterLocationId }
                .first { it.isNotBlank() }

            getTablesUseCase(locationId)
                .onSuccess { tables -> setState { copy(availableTables = tables) } }
                .onFailure { it.printStackTrace() }
        }
    }

    private fun observeRole() {
        viewModelScope.launch {
            sessionManager.session.collect { session ->
                val isStaff = session.role == AuthenticationRole.WAITER
                setState {
                    copy(
                        waiterName = session.waiterUsername,
                        showWaiterVariant = isStaff,
                        locationAddress = session.locationAddress
                    )
                }
                if (session.isAuthorized) {
                    if (!currentState.hasLoadedReservations) {
                        getReservations()
                    }
                } else {
                    setState { copy(reservations = emptyList(), hasLoadedReservations = false) }
                }
            }
        }
    }

    private suspend fun searchCustomers(query: String) {
        searchCustomersUseCase(query)
            .onSuccess { customers ->
                setState { copy(newReservationForm = newReservationForm.copy(customerSearchResults = customers)) }
            }
            .onFailure { it.printStackTrace() }
    }

    private suspend fun submitNewReservation() {
        val form = currentState.newReservationForm
        val slot = form.selectedSlot ?: return
        val table = form.selectedTable ?: return

        showLoading()
        createReservationUseCase(
            CreateReservationUseCase.Params(
                guestType = form.customerType,
                customerId = if (form.customerType == CustomerType.EXISTING_CUSTOMER) form.customerId else null,
                tableId = table.id,
                timeSlotId = slot.id,
                date = currentState.selectedDate,
                guests = form.guestCount,
            )
        ).onSuccess {
            setState {
                copy(
                    showNewReservationSheet = false,
                    newReservationForm = ReservationsContract.NewReservationForm()
                )
            }
            showSuccess(UiText.StringResource(Strings.new_reservation_create_success))
            getReservations()
        }.onFailure {
            showError(it.message?.ui() ?: AppErrors.UNKNOWN_ERROR)
        }
        hideLoading()
    }

    private fun generateAnonymousFeedbackQr(reservationId: String) {
        viewModelScope.launch {
            setState { copy(isLoading = true) }
            generateAnonymousFeedbackQrUseCase(reservationId).fold(
                onSuccess = { qrModel ->
                    setState {
                        copy(
                            isLoading = false,
                            qrBitmap = generateQrCode(qrModel.feedbackUrl),
                            showQrDialog = true
                        )
                    }
                },
                onFailure = {
                    setState { copy(isLoading = false) }
                    showError(it.message?.ui() ?: AppErrors.UNKNOWN_ERROR)
                }
            )
        }
    }

    private suspend fun cancelReservation(reservationId: String) {
        showLoading()
        cancelReservationUseCase(CancelReservationUseCase.Params(reservationId)).onSuccess {
            val searchedReservation = currentState.reservations.find {
                when (it) {
                    is ReservationsContract.ReservationListItem.User -> it.data.reservationId == reservationId
                    is ReservationsContract.ReservationListItem.Waiter -> it.data.reservationId == reservationId
                }
            }

            val modifiedReservation = when (searchedReservation) {
                is ReservationsContract.ReservationListItem.User ->
                    searchedReservation.copy(
                        data = searchedReservation.data.copy(
                            status = ReservationStatus.CANCELLED,
                            availableActions = emptyList()
                        )
                    )

                is ReservationsContract.ReservationListItem.Waiter ->
                    searchedReservation.copy(
                        data = searchedReservation.data.copy(
                            status = ReservationStatus.CANCELLED,
                            availableActions = emptyList()
                        )
                    )

                null -> null
            }

            if (modifiedReservation != null) {
                setState {
                    copy(
                        reservations = reservations.map {
                            if (it === searchedReservation) modifiedReservation else it
                        }
                    )
                }
            }


            showSuccess(UiText.StringResource(Strings.reservation_success_cancel))

        }.onFailure {
            showError(it.message?.ui() ?: AppErrors.UNKNOWN_ERROR)
        }
        hideLoading()
    }

    @SuppressLint("UseKtx")
    fun generateQrCode(content: String, size: Int = 512): ImageBitmap? {
        return try {
            val hints = mapOf(
                EncodeHintType.ERROR_CORRECTION to ErrorCorrectionLevel.H,
                EncodeHintType.MARGIN to 1
            )
            val bitMatrix = QRCodeWriter().encode(content, BarcodeFormat.QR_CODE, size, size, hints)
            val bitmap = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
            for (x in 0 until size) {
                for (y in 0 until size) {
                    bitmap[x, y] = if (bitMatrix[x, y]) Color.BLACK else Color.WHITE
                }
            }
            bitmap.asImageBitmap()
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    private suspend fun editReservation() {
        if (currentState.editedReservationModel == null) return

        val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        val formattedDate =
            formatter.format(Date(currentState.editedReservationModel!!.displayDate))
        showLoading()
        editReservationUseCase(
            EditReservationUseCase.Params(
                currentState.editedReservationModel!!.reservationId,
                formattedDate,
                currentState.editReservationForm.selectedSlot!!.id,
                currentState.editReservationForm.guestCount
            )
        ).onSuccess {
            showSuccess(
                UiText.StringResource(Strings.reservation_success_edit)
            )
            val modifiedReservations = currentState.reservations.map { reservation ->
                if (reservation is ReservationsContract.ReservationListItem.User &&
                    reservation.data.reservationId == currentState.editedReservationModel!!.reservationId
                ) {
                    reservation.copy(
                        data = reservation.data.copy(
                            timeFrom = currentState.editReservationForm.selectedSlot!!.from,
                            timeTo = currentState.editReservationForm.selectedSlot!!.to,
                            guests = currentState.editReservationForm.guestCount
                        )
                    )
                } else {
                    reservation
                }
            }
            setState {
                copy(
                    editedReservationModel = null,
                    editReservationForm = ReservationsContract.EditReservationForm(),
                    reservations = modifiedReservations
                )
            }
        }.onFailure {
            showError(it.message?.ui() ?: AppErrors.UNKNOWN_ERROR)
        }

        hideLoading()
    }

    private fun modifyDishQuantity(dishId: String, delta: Int) {
        val dish = currentState.orderForm.items.find { it.dishId == dishId } ?: return
        val modifiedDishes = currentState.orderForm.items.map {
            if (it == dish) it.copy(quantity = it.quantity + delta) else it
        }

        setState {
            copy(
                orderForm = orderForm.copy(
                    items = modifiedDishes
                )
            )
        }
    }

    private suspend fun searchDish() {
        if (currentState.orderForm.searchQuery.isBlank()) return
        showLoading()
        searchDishUseCase(
            SearchDishUseCase.Params(
                currentState.orderForm.locationId,
                currentState.orderForm.searchQuery
            )
        ).onSuccess {
            setState {
                copy(
                    orderForm = orderForm.copy(
                        searchedDishes = it
                    )
                )
            }
        }

        hideLoading()
    }

    private suspend fun createOrder() {
        showLoading()

        createOrderUseCase(
            CreateOrderUseCase.Params(
                currentState.orderForm.reservationId,
                currentState.orderForm.items
            )
        ).onSuccess {
            showSuccess(
                UiText.StringResource(
                    Strings.reservation_order_success,
                )
            )
            setState {
                copy(
                    orderForm = ReservationsContract.OrderForm()
                )
            }

            getReservations()
        }.onFailure {
            showError(it.message?.ui() ?: AppErrors.UNKNOWN_ERROR)
        }

        hideLoading()
    }

    private suspend fun getOrderDetail(reservationId: String, locationId: String) {
        showLoading()
        getOrderDetailUseCase(GetOrderDetailUseCase.Params(reservationId)).onSuccess { order ->
            setState {
                copy(
                    orderForm = orderForm.copy(
                        customerName = order.customerName,
                        locationId = locationId,
                        waiterName = waiterName,
                        items = order.items,
                        reservationId = reservationId
                    )
                )
            }
        }
        hideLoading()
    }


    private suspend fun updateOrder() {
        showLoading()
        updateOrderUseCase(
            UpdateOrderUseCase.Params(
                currentState.orderForm.reservationId,
                currentState.orderForm.items
            )
        ).onSuccess {
            showSuccess(
                UiText.StringResource(
                    Strings.reservation_order_success,
                )
            )
            setState {
                copy(
                    orderForm = ReservationsContract.OrderForm()
                )
            }

            getReservations()
        }.onFailure {
            showError(it.message?.ui() ?: AppErrors.UNKNOWN_ERROR)
        }
        hideLoading()
    }
}
