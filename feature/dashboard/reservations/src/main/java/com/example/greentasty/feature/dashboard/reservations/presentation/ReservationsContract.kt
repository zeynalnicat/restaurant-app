package com.example.greentasty.feature.dashboard.reservations.presentation

import androidx.compose.ui.graphics.ImageBitmap
import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState
import com.example.greentasty.core.common.util.DateTimeUtils
import com.example.greentasty.feature.dashboard.reservations.domain.model.CustomerModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackType
import com.example.greentasty.feature.dashboard.reservations.domain.model.TableModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.TimeSlotModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.UserReservationModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.WaiterDetailsModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.WaiterReservationModel
import com.example.greentasty.feature.dashboard.reservations.presentation.model.CustomerType
import com.example.greentasty.feature.dashboard.reservations.presentation.model.ReservationCardUiModel


sealed interface ReservationsContract {

    sealed interface Intent : UiIntent {
        data class DateChanged(val date: Long) : Intent
        data class TimeChanged(val slot: TimeSlotModel?) : Intent
        data class TableChanged(val table: TableModel?) : Intent
        data object SearchReservations : Intent

        // new reservation form
        data class CustomerTypeChanged(val type: CustomerType) : Intent

        data class CustomerNameChanged(val name: String) : Intent

        data class GuestCountChanged(val count: Int) : Intent

        data class FromTimeSelected(val slot: TimeSlotModel) : Intent

        data class TableSelectedForNew(val table: TableModel) : Intent

        data class CustomerSuggestionSelected(val name: String, val id: String) : Intent

        data object SubmitNewReservation : Intent

        data object OpenNewReservationSheet : Intent

        data object CloseNewReservationSheet : Intent

        data class FeedbackTypeChanged(val type: FeedbackType) : Intent

        data class FeedbackCommentChanged(val comment: String,val aboutServiceQuality: Boolean) : Intent

        data class ReservationSelected(val reservationId: String) : Intent

        data class ClearSelectedReservation(val reservationId: String) : Intent

        data class GetReservationFeedback(val reservationId: String) : Intent

        data class CloseOrder(val reservationId: String) : Intent

        data object CloseOrderSheetDismissed: Intent

        data class SwipeToClose(val id: String) : Intent

        data class RateQuality(val rating: Double,val aboutServiceQuality: Boolean) : Intent

        data object DismissQrDialog : Intent

        data object UpdateFeedback : Intent

        data object SubmitFeedback : Intent

        data object Refresh : Intent

        data class CancelReservation(val reservationId:String):Intent

        data class EditReservation(val reservation: ReservationCardUiModel):Intent

        data object CloseEditReservationSheet: Intent

        data object SubmitEditReservation: Intent


    }

    sealed interface Effect : UiEffect


    data class State(
        val reservations: List<ReservationListItem> = emptyList(),
        val selectedForCloseOrder: WaiterReservationModel? = null,
        val isLoading: Boolean = false,
        val selectedDate: String = "",
        val availableTimeSlots: List<TimeSlotModel> = emptyList(),
        val guestCount: Int = 2,
        val selectedTimeSlot: TimeSlotModel? = null,
        val availableTables: List<TableModel> = emptyList(),
        val selectedTable: TableModel? = null,
        val waiterName: String = "",
        val showWaiterVariant: Boolean = false,
        val hasLoadedReservations: Boolean = false,
        val lastSearchedDate: String = "",
        val lastSearchedTimeSlotId: String? = null,
        val showWaiterGreeting: Boolean = false,
        val showFilters: Boolean = false,
        val showManagementBar: Boolean = false,
        val reservationWaiterDetail: WaiterDetailsModel = WaiterDetailsModel.EMPTY,
        val serviceComment: String = "",
        val cuisineComment: String = "",
        val serviceRating: Double = 2.0,
        val cuisineRating: Double = 2.0,
        val selectedReservationId: String = "",
        val updateFeedback: Boolean = false,
        val selectedFeedbackTab: FeedbackType = FeedbackType.SERVICE_QUALITY,
        // new reservation
        val newReservationForm: NewReservationForm = NewReservationForm(),
        val showNewReservationSheet: Boolean = false,
        val locationAddress: String? = null,
        val showCloseOrderSheet: Boolean = false,
        val qrBitmap: ImageBitmap? = null,
        val showQrDialog: Boolean = false,
        val editedReservationModel: ReservationCardUiModel? = null,

    ) : UiState {

        val activeDisplayDate: String get() = DateTimeUtils.formatToDisplayDate(selectedDate)
        val selectedDisplayDate: String get() = DateTimeUtils.formatToDisplayDate(lastSearchedDate.ifEmpty { selectedDate })
        val showReservationSummary: Boolean get() = reservations.isNotEmpty()

        val isCreateReservationAvailable: Boolean
            get() {
                val isBasicDetailsValid =
                    newReservationForm.selectedSlot != null && newReservationForm.selectedTable != null
                val isCustomerValid =
                    if (newReservationForm.customerType == CustomerType.EXISTING_CUSTOMER) {
                        newReservationForm.customerName.isNotEmpty()
                    } else {
                        true
                    }
                return isBasicDetailsValid && isCustomerValid
            }
    }


    sealed interface ReservationListItem {
        val timeFrom: String
        val displayDate: String

        data class User(val data: UserReservationModel) : ReservationListItem {
            override val timeFrom: String get() = data.timeFrom
            override val displayDate: String get() = data.displayDate
        }

        data class Waiter(val data: WaiterReservationModel) : ReservationListItem {
            override val timeFrom: String get() = data.timeSlot.from
            override val displayDate: String get() = data.displayDate
        }
    }


    data class NewReservationForm(
        val customerType: CustomerType = CustomerType.VISITOR,
        val customerName: String = "",
        val customerId: String? = null,
        val guestCount: Int = 1,
        val selectedSlot: TimeSlotModel? = null,
        val selectedTable: TableModel? = null,
        val customerSearchResults: List<CustomerModel> = emptyList(),
    )


    data class CloseOrderDetails(
        val tableNumber: String,
        val customerName: String,
        val guestsCount: Int,
        val timeSlot: String
    )
}