package com.example.greentasty.feature.dashboard.reservations.presentation

import com.example.greentasty.core.common.AuthenticationRole
import com.example.greentasty.core.database.Session
import com.example.greentasty.core.database.SessionManager
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationStatus
import com.example.greentasty.feature.dashboard.reservations.domain.model.UserReservationModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.TimeSlotModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.OrderDishModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.WaiterReservationModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.CustomerModel
import com.example.greentasty.feature.dashboard.reservations.presentation.model.CustomerType
import com.example.greentasty.feature.dashboard.reservations.presentation.model.ReservationCardUiModel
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
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlinx.coroutines.test.advanceUntilIdle
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ReservationsViewModelTest {

    private val getReservationsUseCase: GetReservationsUseCase = mockk()
    private val getAvailableTimesUseCase: GetAvailableTimesUseCase = mockk()
    private val getTablesUseCase: GetTablesUseCase = mockk()
    private val searchCustomersUseCase: SearchCustomersUseCase = mockk()
    private val createReservationUseCase: CreateReservationUseCase = mockk()
    private val cancelReservationUseCase: CancelReservationUseCase = mockk()
    private val generateAnonymousFeedbackQrUseCase: GenerateAnonymousFeedbackQrUseCase = mockk()
    private val editReservationUseCase: EditReservationUseCase = mockk()
    private val createOrderUseCase: CreateOrderUseCase = mockk()
    private val searchDishUseCase: SearchDishUseCase = mockk()
    private val getOrderDetailUseCase: GetOrderDetailUseCase = mockk()
    private val updateOrderUseCase: UpdateOrderUseCase = mockk()
    private val saveReservationsLocallyUseCase: SaveUserReservationsLocallyUseCase = mockk(relaxed = true)
    private val saveWaiterReservationsLocallyUseCase: SaveWaiterReservationsLocallyUseCase = mockk(relaxed = true)
    private val getWaiterReservationsUseCase: GetWaiterReservationsUseCase = mockk()
    private val sessionManager: SessionManager = mockk()

    private lateinit var viewModel: ReservationsViewModel
    private val testDispatcher = StandardTestDispatcher()
    private val sessionFlow = MutableStateFlow(Session("", AuthenticationRole.GUEST, "", "", "", false, null))

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        every { sessionManager.session } returns sessionFlow
        
        coEvery { getAvailableTimesUseCase(Unit) } returns Result.success(emptyList())
        coEvery { getTablesUseCase(any()) } returns Result.success(emptyList())
        coEvery { getReservationsUseCase(Unit) } returns Result.success(emptyList())
        coEvery { getWaiterReservationsUseCase(any()) } returns Result.success(emptyList())
        
        viewModel = ReservationsViewModel(
            getReservationsUseCase,
            getAvailableTimesUseCase,
            getTablesUseCase,
            searchCustomersUseCase,
            createReservationUseCase,
            cancelReservationUseCase,
            generateAnonymousFeedbackQrUseCase,
            editReservationUseCase,
            createOrderUseCase,
            searchDishUseCase,
            getOrderDetailUseCase,
            updateOrderUseCase,
            saveReservationsLocallyUseCase,
            saveWaiterReservationsLocallyUseCase,
            getWaiterReservationsUseCase,
            sessionManager
        )
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial state should be correct`() = runTest {
        advanceUntilIdle()
        assertFalse(viewModel.currentState.isLoading)
        assertTrue(viewModel.currentState.reservations.isEmpty())
    }

    @Test
    fun `Refresh intent should trigger reloading reservations`() = runTest {
        coEvery { getReservationsUseCase(Unit) } returns Result.success(emptyList())
        sessionFlow.value = Session("token", AuthenticationRole.CUSTOMER, "", "", "", true, "EMAIL")
        advanceUntilIdle()

        viewModel.onIntent(ReservationsContract.Intent.Refresh)
        advanceUntilIdle()
        
        assertTrue(viewModel.currentState.hasLoadedReservations)
    }

    @Test
    fun `SubmitNewReservation success should clear form and close sheet`() = runTest {
        coEvery { createReservationUseCase(any()) } returns Result.success(mockk(relaxed = true))
        coEvery { getReservationsUseCase(Unit) } returns Result.success(emptyList())

        viewModel.onIntent(ReservationsContract.Intent.OpenNewReservationSheet)
        viewModel.onIntent(ReservationsContract.Intent.TableSelectedForNew(mockk(relaxed = true)))
        viewModel.onIntent(ReservationsContract.Intent.FromTimeSelected(mockk(relaxed = true)))
        
        viewModel.onIntent(ReservationsContract.Intent.SubmitNewReservation)
        advanceUntilIdle()
        
        assertFalse(viewModel.currentState.showNewReservationSheet)
        assertTrue(viewModel.currentState.newReservationForm.customerName.isEmpty())
    }

    @Test
    fun `SubmitNewReservation failure should show error but keep sheet`() = runTest {
        coEvery { createReservationUseCase(any()) } returns Result.failure(Exception("Creation failed"))
        
        viewModel.onIntent(ReservationsContract.Intent.OpenNewReservationSheet)
        viewModel.onIntent(ReservationsContract.Intent.TableSelectedForNew(mockk(relaxed = true)))
        viewModel.onIntent(ReservationsContract.Intent.FromTimeSelected(mockk(relaxed = true)))
        
        viewModel.onIntent(ReservationsContract.Intent.SubmitNewReservation)
        advanceUntilIdle()
        
        assertTrue(viewModel.currentState.showNewReservationSheet)
    }

    @Test
    fun `CancelReservation success should update reservation status in list`() = runTest {
        val reservationId = "res123"
        val initialReservation = UserReservationModel(
            reservationId = reservationId,
            locationName = "Location",
            date = "2023-10-10",
            timeFrom = "10:00",
            timeTo = "11:00",
            guests = 2,
            status = ReservationStatus.RESERVED,
            availableActions = listOf(),
            locationId = "loc1",
            tableNumber = 1,
            canPreOrder = true,
            hasPreOrder = false
        )
        
        coEvery { getReservationsUseCase(Unit) } returns Result.success(listOf(initialReservation))
        coEvery { cancelReservationUseCase(any()) } returns Result.success(Unit)

        sessionFlow.value = Session("token", AuthenticationRole.CUSTOMER, "", "", "", true, "EMAIL")
        advanceUntilIdle()
        
        // Load the reservation
        viewModel.onIntent(ReservationsContract.Intent.Refresh)
        advanceUntilIdle()

        viewModel.onIntent(ReservationsContract.Intent.CancelReservation(reservationId))
        advanceUntilIdle()
        
        val updated = (viewModel.currentState.reservations.first() as ReservationsContract.ReservationListItem.User).data
        assertEquals(ReservationStatus.CANCELLED, updated.status)
    }


    @Test
    fun `Waiter flow should load waiter reservations when role is WAITER`() = runTest {
        val waiterReservation = mockk<WaiterReservationModel>(relaxed = true)
        every { waiterReservation.timeSlot } returns TimeSlotModel("1", "10:00", "11:00")
        every { waiterReservation.displayDate } returns "2023-10-10"
        every { waiterReservation.reservationId } returns "res_waiter"

        coEvery { getWaiterReservationsUseCase(any()) } returns Result.success(listOf(waiterReservation))

        sessionFlow.value = Session("token", AuthenticationRole.WAITER, "waiter1", "loc1", "Address", true, "EMAIL")
        advanceUntilIdle()
        
        viewModel.onIntent(ReservationsContract.Intent.Refresh)
        advanceUntilIdle()

        assertTrue(viewModel.currentState.showWaiterVariant)
        assertTrue(viewModel.currentState.reservations.first() is ReservationsContract.ReservationListItem.Waiter)
        coVerify { getWaiterReservationsUseCase(any()) }
    }

    @Test
    fun `CustomerNameChanged should trigger customer search after delay`() = runTest {
        coEvery { searchCustomersUseCase(any()) } returns Result.success(listOf(mockk(relaxed = true)))
        
        viewModel.onIntent(ReservationsContract.Intent.CustomerTypeChanged(CustomerType.EXISTING_CUSTOMER))
        viewModel.onIntent(ReservationsContract.Intent.CustomerNameChanged("John"))
        
        testDispatcher.scheduler.advanceTimeBy(201)
        testDispatcher.scheduler.runCurrent()
        
        coVerify { searchCustomersUseCase("John") }
        assertFalse(viewModel.currentState.newReservationForm.customerSearchResults.isEmpty())
    }

    @Test
    fun `DishSelected should add or update dish in order form`() = runTest {
        val dish = OrderDishModel(
            dishId = "dish1", name = "Pizza", description = "", imageUrl = "", price = 10.0, quantity = 1
        )
        
        viewModel.onIntent(ReservationsContract.Intent.DishSelected(dish))
        advanceUntilIdle()
        
        assertEquals(1, viewModel.currentState.orderForm.items.size)
        
        // Select again should increase quantity
        viewModel.onIntent(ReservationsContract.Intent.DishSelected(dish))
        advanceUntilIdle()
        
        assertEquals(1, viewModel.currentState.orderForm.items.size)
        assertEquals(2, viewModel.currentState.orderForm.items.first().quantity)
    }

    @Test
    fun `DishRemoved should remove dish from order form`() = runTest {
        val dish = OrderDishModel(
            dishId = "dish1", name = "Pizza", description = "", imageUrl = "", price = 10.0, quantity = 1
        )
        
        viewModel.onIntent(ReservationsContract.Intent.DishSelected(dish))
        advanceUntilIdle()
        
        viewModel.onIntent(ReservationsContract.Intent.DishRemoved(dish))
        advanceUntilIdle()
        
        assertTrue(viewModel.currentState.orderForm.items.isEmpty())
    }

    @Test
    fun `DishCountChanged should modify dish quantity`() = runTest {
        val dish = OrderDishModel(
            dishId = "dish1", name = "Pizza", description = "", imageUrl = "", price = 10.0, quantity = 1
        )
        
        viewModel.onIntent(ReservationsContract.Intent.DishSelected(dish))
        advanceUntilIdle()
        
        viewModel.onIntent(ReservationsContract.Intent.DishCountChanged("dish1", 2))
        advanceUntilIdle()
        
        assertEquals(3, viewModel.currentState.orderForm.items.first().quantity)
    }

    @Test
    fun `SwipeToClose should trigger QR code generation after delay`() = runTest {
        coEvery { generateAnonymousFeedbackQrUseCase(any()) } returns Result.success(mockk(relaxed = true))
        
        viewModel.onIntent(ReservationsContract.Intent.SwipeToClose("res1"))
        
        testDispatcher.scheduler.advanceTimeBy(501)
        testDispatcher.scheduler.runCurrent()
        
        assertTrue(viewModel.currentState.showQrDialog)
        coVerify { generateAnonymousFeedbackQrUseCase("res1") }
    }
    
    @Test
    fun `DismissQrDialog should clear QR state`() = runTest {
        viewModel.onIntent(ReservationsContract.Intent.DismissQrDialog)
        advanceUntilIdle()
        
        assertFalse(viewModel.currentState.showQrDialog)
        assertNull(viewModel.currentState.qrBitmap)
    }
}
