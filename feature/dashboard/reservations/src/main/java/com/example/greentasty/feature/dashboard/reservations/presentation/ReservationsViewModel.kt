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
import com.example.greentasty.core.database.SessionManager
import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackRequestDetailEntity
import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackRequestEntity
import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackType
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationStatus
import com.example.greentasty.feature.dashboard.reservations.domain.model.TimeSlotModel
import com.example.greentasty.feature.dashboard.reservations.domain.repository.ReservationsRepository
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.CancelReservationUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.CreateReservationUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.EditReservationUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.GenerateAnonymousFeedbackQrUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.GetAvailableTimesUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.GetReservationFeedbackUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.GetReservationWaiterDetailsUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.GetReservationsUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.GetTablesUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.SearchCustomersUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.SubmitFeedbackUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.UpdateReservationFeedbackUseCase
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
    private val reservationsRepository: ReservationsRepository,
    private val getFeedbackDetailsUseCase: GetReservationWaiterDetailsUseCase,
    private val submitFeedbackUseCase: SubmitFeedbackUseCase,
    private val getReservationFeedbackUseCase: GetReservationFeedbackUseCase,
    private val updateReservationFeedbackUseCase: UpdateReservationFeedbackUseCase,
    private val searchCustomersUseCase: SearchCustomersUseCase,
    private val createReservationUseCase: CreateReservationUseCase,
    private val cancelReservationUseCase: CancelReservationUseCase,
    private val generateAnonymousFeedbackQrUseCase: GenerateAnonymousFeedbackQrUseCase,
    private val editReservationUseCase: EditReservationUseCase,
    private val sessionManager: SessionManager,
) :
    BaseViewModel<ReservationsContract.State, ReservationsContract.Intent, ReservationsContract.Effect>(
        ReservationsContract.State(
            selectedDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date()),
        )
    ) {

    private var customerSearchJob: Job? = null

    init {
        observeRole()
        getAvailableTimes()
        getTables()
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
                    copy(
                        selectedTimeSlot = if (selectedTimeSlot?.id == intent.slot?.id) null else intent.slot
                    )
                }
            }

            is ReservationsContract.Intent.TableChanged -> {
                setState {
                    copy(selectedTable = if (selectedTable?.id == intent.table?.id) null else intent.table)
                }
            }

            is ReservationsContract.Intent.FeedbackTypeChanged -> {
                setState { copy(selectedFeedbackTab = intent.type) }
            }

            is ReservationsContract.Intent.FeedbackCommentChanged -> {
                if (intent.aboutServiceQuality) {
                    setState { copy(serviceComment = intent.comment) }
                    return
                }
                setState { copy(cuisineComment = intent.comment) }
            }

            is ReservationsContract.Intent.ReservationSelected -> {
                setState { copy(selectedReservationId = intent.reservationId) }
                getFeedbackWaiterDetails()
            }

            is ReservationsContract.Intent.ClearSelectedReservation -> {
                setState {
                    copy(
                        selectedReservationId = "",
                        cuisineComment = "",
                        serviceComment = "",
                        selectedFeedbackTab = FeedbackType.SERVICE_QUALITY,
                        updateFeedback = false,
                    )
                }
            }

            ReservationsContract.Intent.SubmitFeedback -> {
                submitFeedback()
            }

            is ReservationsContract.Intent.GetReservationFeedback -> {
                setState {
                    copy(
                        selectedReservationId = intent.reservationId,
                        updateFeedback = true
                    )
                }
                getReservationFeedback()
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
                    copy(
                        showCloseOrderSheet = false,
                        selectedForCloseOrder = null
                    )
                }
            }

            ReservationsContract.Intent.DismissQrDialog -> {
                setState {
                    copy(
                        showQrDialog = false,
                        qrBitmap = null
                    )
                }
            }

            is ReservationsContract.Intent.SwipeToClose -> {
                setState { copy(isLoading = true) }
                delay(500.milliseconds)
                // fake loading and delay to see animation
                setState { copy(showCloseOrderSheet = false, selectedForCloseOrder = null) }
                generateAnonymousFeedbackQr(intent.id)
            }

            ReservationsContract.Intent.UpdateFeedback -> {
                updateFeedback()
            }

            ReservationsContract.Intent.SearchReservations -> {
                viewModelScope.launch { getReservations() }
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
                        copy(
                            newReservationForm = newReservationForm.copy(
                                customerSearchResults = emptyList()
                            )
                        )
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

            is ReservationsContract.Intent.RateQuality -> {
                setState {
                    copy(
                        selectedFeedbackTab = if (intent.aboutServiceQuality) FeedbackType.SERVICE_QUALITY else FeedbackType.CUISINE_EXPERIENCE,
                        serviceRating = if (intent.aboutServiceQuality) intent.rating else serviceRating,
                        cuisineRating = if (!intent.aboutServiceQuality) intent.rating else cuisineRating,
                    )
                }
            }

            is ReservationsContract.Intent.CancelReservation -> {
                cancelReservation(intent.reservationId)
            }

            is ReservationsContract.Intent.EditReservation -> {
                setState {
                    copy(
                        editedReservationModel = intent.reservation,
                        selectedDate = intent.reservation.displayDate,
                        selectedTimeSlot = TimeSlotModel(
                            id = currentState.availableTimeSlots.find { it.to == intent.reservation.timeTo }?.id
                                ?: "",
                            from = intent.reservation.timeFrom,
                            to = intent.reservation.timeTo,
                        ),
                        guestCount = intent.reservation.guests

                    )
                }

            }

            ReservationsContract.Intent.CloseEditReservationSheet -> {
                setState {
                    copy(
                        editedReservationModel = null,
                        selectedDate = "",
                        selectedTimeSlot = null,
                        guestCount = 2
                    )
                }
            }

            ReservationsContract.Intent.SubmitEditReservation -> {
                editReservation()
            }
        }
    }


    private suspend fun getReservations() {
        if (currentState.hasLoadedReservations) return
        setState { copy(isLoading = true) }
        val role = sessionManager.session.first().role

        if (role == AuthenticationRole.WAITER) fetchWaiterReservations()
        else fetchUserReservations()
    }

    private suspend fun fetchWaiterReservations() {
        reservationsRepository.getWaiterReservations(
            date = currentState.selectedDate,
            timeSlotId = currentState.selectedTimeSlot?.id,
            tableId = currentState.selectedTable?.id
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
        }.onFailure {
            setState {
                copy(
                    hasLoadedReservations = true,
                    isLoading = false
                )
            }
            it.printStackTrace()
        }
    }

    private suspend fun fetchUserReservations() {
        getReservationsUseCase(Unit).onSuccess { userList ->
            setState {
                copy(
                    reservations = userList.map {
                        ReservationsContract.ReservationListItem.User(
                            it
                        )
                    },
                    hasLoadedReservations = true,
                    isLoading = false
                )
            }
        }.onFailure {
            setState {
                copy(
                    hasLoadedReservations = true,
                    isLoading = false
                )
            }
            it.printStackTrace()
        }
    }

    private fun getAvailableTimes() {
        viewModelScope.launch {
            getAvailableTimesUseCase(Unit).onSuccess { times ->
                setState {
                    copy(availableTimeSlots = times)
                }
            }.onFailure {
                it.printStackTrace()
            }
        }
    }

    private fun getTables() {
        viewModelScope.launch {
            val locationId = sessionManager.session
                .map { it.waiterLocationId }
                .first { it.isNotBlank() }   // wait until we have a real location

            getTablesUseCase(locationId)
                .onSuccess { tables -> setState { copy(availableTables = tables) } }
                .onFailure { it.printStackTrace() }
        }
    }

    private fun observeRole() {
        if (currentState.hasLoadedReservations) return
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

                if (session.isAuthorized && !currentState.hasLoadedReservations) {
                    getReservations()
                } else {
                    setState {
                        copy(
                            reservations = emptyList(),
                            hasLoadedReservations = false
                        )
                    }
                }
            }
        }
    }

    private suspend fun getFeedbackWaiterDetails() {
        showLoading()
        getFeedbackDetailsUseCase(
            params = GetReservationWaiterDetailsUseCase.Params(
                currentState.selectedReservationId
            )
        ).onSuccess {
            setState {
                copy(
                    reservationWaiterDetail = it
                )
            }
        }
        hideLoading()
    }

    private suspend fun submitFeedback() {
        showLoading()
        submitFeedbackUseCase(
            params = SubmitFeedbackUseCase.Params(
                currentState.selectedReservationId,
                FeedbackRequestEntity(
                    feedbacks = listOf(
                        FeedbackRequestDetailEntity(
                            type = FeedbackType.SERVICE_QUALITY,
                            description = currentState.serviceComment,
                            rating = currentState.serviceRating
                        ),
                        FeedbackRequestDetailEntity(
                            type = FeedbackType.CUISINE_EXPERIENCE,
                            description = currentState.cuisineComment,
                            rating = currentState.cuisineRating
                        ),
                    )

                )
            )
        ).onSuccess {
            setState {
                copy(
                    selectedReservationId = "",
                    cuisineComment = "",
                    serviceComment = "",
                    selectedFeedbackTab = FeedbackType.SERVICE_QUALITY,
                    updateFeedback = false
                )


            }
            showSuccess(UiText.StringResource(Strings.reservation_submit_feedback_success))
        }
            .onFailure {
                showError(it.message ?: AppErrors.UNKNOWN_ERROR)
            }

        hideLoading()
    }

    private suspend fun getReservationFeedback() {
        showLoading()
        getReservationFeedbackUseCase(params = GetReservationFeedbackUseCase.Params(currentState.selectedReservationId)).onSuccess { feedbacks ->

            feedbacks.forEach {
                when (it.type) {
                    FeedbackType.SERVICE_QUALITY -> setState {
                        copy(
                            serviceComment = it.comment,
                            serviceRating = it.rating,
                            reservationWaiterDetail = it.waiterDetails
                        )
                    }

                    FeedbackType.CUISINE_EXPERIENCE -> setState {
                        copy(
                            cuisineComment = it.comment,
                            cuisineRating = it.rating
                        )
                    }
                }
            }

        }
        hideLoading()
    }

    private suspend fun searchCustomers(query: String) {
        searchCustomersUseCase(query)
            .onSuccess { customers ->
                setState {
                    copy(
                        newReservationForm = newReservationForm.copy(
                            customerSearchResults = customers
                        )
                    )
                }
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
                    newReservationForm = ReservationsContract.NewReservationForm(), // clean form
                )
            }
            showSuccess(UiText.StringResource(Strings.new_reservation_create_success))
            getReservations()
        }.onFailure {
            showError(it.message ?: AppErrors.UNKNOWN_ERROR)
        }
        hideLoading()
    }

    private suspend fun updateFeedback() {
        showLoading()
        updateReservationFeedbackUseCase(
            params = UpdateReservationFeedbackUseCase.Params(
                currentState.selectedReservationId,
                FeedbackRequestEntity(
                    feedbacks = listOf(
                        FeedbackRequestDetailEntity(
                            type = FeedbackType.SERVICE_QUALITY,
                            description = currentState.serviceComment,
                            rating = currentState.serviceRating
                        ),
                        FeedbackRequestDetailEntity(
                            type = FeedbackType.CUISINE_EXPERIENCE,
                            description = currentState.cuisineComment,
                            rating = currentState.cuisineRating
                        ),
                    )

                )
            )

        ).onSuccess {
            showSuccess(UiText.StringResource(Strings.reservation_update_feedback_success))
            setState {
                copy(
                    selectedReservationId = "",
                    cuisineComment = "",
                    serviceComment = "",
                    selectedFeedbackTab = FeedbackType.SERVICE_QUALITY,
                    updateFeedback = false
                )
            }

        }.onFailure {
            showError(it.message ?: AppErrors.UNKNOWN_ERROR)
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
                    showError(it.message ?: AppErrors.UNKNOWN_ERROR)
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
            showError(it.message ?: AppErrors.UNKNOWN_ERROR)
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

            val bitMatrix = QRCodeWriter().encode(
                content,
                BarcodeFormat.QR_CODE,
                size,
                size,
                hints
            )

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
                currentState.selectedTimeSlot!!.id,
                currentState.guestCount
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
                            timeFrom = currentState.selectedTimeSlot!!.from,
                            timeTo = currentState.selectedTimeSlot!!.to,
                            guests = currentState.guestCount
                        )
                    )
                } else {
                    reservation
                }
            }
            setState {
                copy(
                    editedReservationModel = null,
                    selectedDate = "",
                    selectedTimeSlot = null,
                    guestCount = 2,
                    reservations = modifiedReservations
                )
            }
        }.onFailure {
            showError(it.message ?: AppErrors.UNKNOWN_ERROR)
        }
        hideLoading()
    }
}

