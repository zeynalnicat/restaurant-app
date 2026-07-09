package com.example.greentasty.feature.dashboard.reservations.domain.model

import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.core.common.util.DateTimeUtils

data class UserReservationModel(
    val reservationId: String,
    val locationName: String,
    val date: String,
    val locationId: String,
    val timeFrom: String,
    val timeTo: String,
    val guests: Int,
    val tableNumber: Int,
    val status: ReservationStatus,
    val availableActions: List<ReservationActions>,
    val canPreOrder: Boolean,
    val hasPreOrder: Boolean,
) {
    val displayDate: String
        get() = DateTimeUtils.formatToDisplayDate(date)

    companion object {
        val mock = UserReservationModel(
            reservationId = "1",
            locationName = "Khatai strict, 52",
            date = "Mar 14, 2028",
            timeFrom = "12:15 p.m.",
            timeTo = "1:45 p.m.",
            guests = 4,
            tableNumber = 1,
            status = ReservationStatus.RESERVED,
            availableActions = listOf(ReservationActions.CANCEL, ReservationActions.EDIT),
            canPreOrder = true,
            hasPreOrder = false,
            locationId = "1"

        )
    }
}

enum class ReservationActions(val title: Int) {
    CANCEL(Strings.reservation_action_cancel),
    EDIT(Strings.reservation_action_edit),
    LEAVE_FEEDBACK(Strings.reservation_action_leave_feedback),
    UPDATE_FEEDBACK(Strings.reservation_action_update_feedback),
    PRE_ORDER(Strings.reservation_action_pre_order),
    CREATE_ORDER(Strings.reservation_action_create_order),
    EDIT_ORDER(Strings.reservation_action_edit_order),
    EDIT_PRE_ORDER(Strings.reservation_action_edit_pre_order),
    ANONYMOUS_FEEDBACK(Strings.reservation_action_close_order)
}

enum class ReservationStatus(val title: Int) {
    RESERVED(Strings.reservation_status_reserved),
    CANCELLED(Strings.reservation_status_cancelled),
    COMPLETED(Strings.reservation_status_completed),
    IN_PROGRESS(Strings.reservation_status_in_progress),
    FINISHED(Strings.reservation_status_finished),
    UNKNOWN(Strings.reservation_status_unknown)
}