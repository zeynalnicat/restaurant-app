package com.example.greentasty.feature.dashboard.reservations.data.mapper

import com.example.greentasty.feature.dashboard.reservations.data.model.TimeSlotDto
import com.example.greentasty.feature.dashboard.reservations.data.model.WaiterReservationDto
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationActions
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationStatus
import org.junit.Assert.assertEquals
import org.junit.Test

class ReservationsResponseMapperTest {

    @Test
    fun `WaiterReservationDto toModel should map correctly`() {
        val dto = WaiterReservationDto(
            reservationId = "res-abc-001",
            locationAddress = "48 Nizami Street, Baku",
            date = "Oct 12, 2024",
            timeSlot = TimeSlotDto("ts-1", "10:30 a.m.", "12:00 p.m."),
            preOrdersCount = 2,
            hasPreOrders = true,
            clientId = "usr-001",
            clientName = "Jonson",
            clientSurname = "Doe",
            clientRole = "CUSTOMER",
            guestType = "EXISTING_CUSTOMER",
            visitorNumber = null,
            guestsCount = 4,
            tableNumber = 1,
            status = "IN_PROGRESS",
            availableActions = listOf("EDIT_ORDER")
        )

        val model = dto.toModel()

        assertEquals("res-abc-001", model.reservationId)
        assertEquals("48 Nizami Street, Baku", model.locationAddress)
        assertEquals("Oct 12, 2024", model.date)
        assertEquals("10:30 a.m.", model.timeSlot.from)
        assertEquals(2, model.preOrdersCount)
        assertEquals(true, model.hasPreOrders)
        assertEquals("Jonson", model.clientName)
        assertEquals("Doe", model.clientSurname)
        assertEquals(4, model.guestsCount)
        assertEquals(1, model.tableNumber)
        assertEquals(ReservationStatus.IN_PROGRESS, model.status)
        assertEquals(listOf(ReservationActions.EDIT_ORDER), model.availableActions)
    }

    @Test
    fun `toActionsDomain should map CREATE_ORDER correctly`() {
        val action = "CREATE_ORDER".toActionsDomain()
        assertEquals(ReservationActions.CREATE_ORDER, action)
    }

    @Test
    fun `toActionsDomain should map EDIT_ORDER correctly`() {
        val action = "EDIT_ORDER".toActionsDomain()
        assertEquals(ReservationActions.EDIT_ORDER, action)
    }
}
