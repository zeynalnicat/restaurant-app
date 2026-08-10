package com.example.greentasty.feature.dashboard.reservations.presentation

import com.example.greentasty.core.common.AuthenticationRole
import com.example.greentasty.core.database.Session
import com.example.greentasty.core.database.SessionManager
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
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ReservationsViewModelTest {

    private val getReservationsUseCase: GetReservationsUseCase = mockk(relaxed = true)
    private val getAvailableTimesUseCase: GetAvailableTimesUseCase = mockk(relaxed = true)
    private val getTablesUseCase: GetTablesUseCase = mockk(relaxed = true)
    private val searchCustomersUseCase: SearchCustomersUseCase = mockk(relaxed = true)
    private val createReservationUseCase: CreateReservationUseCase = mockk(relaxed = true)
    private val cancelReservationUseCase: CancelReservationUseCase = mockk(relaxed = true)
    private val generateAnonymousFeedbackQrUseCase: GenerateAnonymousFeedbackQrUseCase = mockk(relaxed = true)
    private val editReservationUseCase: EditReservationUseCase = mockk(relaxed = true)
    private val createOrderUseCase: CreateOrderUseCase = mockk(relaxed = true)
    private val searchDishUseCase: SearchDishUseCase = mockk(relaxed = true)
    private val getOrderDetailUseCase: GetOrderDetailUseCase = mockk(relaxed = true)
    private val updateOrderUseCase: UpdateOrderUseCase = mockk(relaxed = true)
    private val saveReservationsLocallyUseCase: SaveUserReservationsLocallyUseCase = mockk(relaxed = true)
    private val saveWaiterReservationsLocallyUseCase: SaveWaiterReservationsLocallyUseCase = mockk(relaxed = true)
    private val getWaiterReservationsUseCase: GetWaiterReservationsUseCase = mockk(relaxed = true)
    private val sessionManager: SessionManager = mockk(relaxed = true)

    private lateinit var viewModel: ReservationsViewModel
    private val testDispatcher = StandardTestDispatcher()
    private val sessionFlow = MutableStateFlow(Session("", AuthenticationRole.GUEST, "", "", "", false, null))

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        every { sessionManager.session } returns sessionFlow
        
        // Default success responses for main initialization calls
        coEvery { getAvailableTimesUseCase(Unit) } returns Result.success(emptyList())
        coEvery { getTablesUseCase(any()) } returns Result.success(emptyList())
        coEvery { getReservationsUseCase(Unit) } returns Result.success(emptyList())
        coEvery { saveReservationsLocallyUseCase(any()) } returns Result.success(Unit)
        coEvery { saveWaiterReservationsLocallyUseCase(any()) } returns Result.success(Unit)
        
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
        testDispatcher.scheduler.advanceUntilIdle()
        assertFalse(viewModel.currentState.isLoading)
        assertTrue(viewModel.currentState.reservations.isEmpty())
    }

    @Test
    fun `Refresh intent should trigger reloading reservations`() = runTest {
        // Prepare mock for this test
        coEvery { getReservationsUseCase(Unit) } returns Result.success(emptyList())
        
        // Ensure we are authorized so getReservations actually does something
        sessionFlow.value = Session("token", AuthenticationRole.CUSTOMER, "", "", "", true, null)
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.onIntent(ReservationsContract.Intent.Refresh)
        testDispatcher.scheduler.advanceUntilIdle()
        
        assertTrue(viewModel.currentState.hasLoadedReservations)
        assertFalse(viewModel.currentState.isLoading)
    }

    @Test
    fun `GetReservations failure should update state correctly`() = runTest {
        // Reset state to not loaded
        sessionFlow.value = Session("", AuthenticationRole.GUEST, "", "", "", false, null)
        testDispatcher.scheduler.advanceUntilIdle()

        // Mock failure
        coEvery { getReservationsUseCase(Unit) } returns Result.failure(Exception("Error"))
        
        // Trigger loading by becoming authorized
        sessionFlow.value = Session("token", AuthenticationRole.CUSTOMER, "", "", "", true, null)
        testDispatcher.scheduler.advanceUntilIdle()

        assertFalse(viewModel.currentState.isLoading)
        assertTrue(viewModel.currentState.hasLoadedReservations)
        assertTrue(viewModel.currentState.reservations.isEmpty())
    }

    @Test
    fun `SubmitNewReservation should show loading then success`() = runTest {
        coEvery { createReservationUseCase(any()) } returns Result.success(mockk(relaxed = true))
        coEvery { getReservationsUseCase(Unit) } returns Result.success(emptyList())

        viewModel.onIntent(ReservationsContract.Intent.TableSelectedForNew(mockk(relaxed = true)))
        viewModel.onIntent(ReservationsContract.Intent.FromTimeSelected(mockk(relaxed = true)))
        
        viewModel.onIntent(ReservationsContract.Intent.SubmitNewReservation)
        testDispatcher.scheduler.advanceUntilIdle()
        
        assertFalse(viewModel.currentState.isLoading)
        assertFalse(viewModel.currentState.showNewReservationSheet)
    }
}
