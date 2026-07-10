package com.example.greentasty.feature.dashboard.reservations.presentation

import com.example.greentasty.core.common.AuthenticationRole
import com.example.greentasty.core.database.Session
import com.example.greentasty.core.database.SessionManager
import com.example.greentasty.feature.dashboard.reservations.domain.repository.ReservationsRepository
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.CancelReservationUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.CreateReservationUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.EditReservationUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.GenerateAnonymousFeedbackQrUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.GetAvailableTimesUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.GetReservationsUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.GetTablesUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.SearchCustomersUseCase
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
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ReservationsViewModelTest {

    private val getReservationsUseCase: GetReservationsUseCase = mockk()
    private val getAvailableTimesUseCase: GetAvailableTimesUseCase = mockk()
    private val getTablesUseCase: GetTablesUseCase = mockk()
    private val reservationsRepository: ReservationsRepository = mockk()
    private val searchCustomersUseCase: SearchCustomersUseCase = mockk()
    private val createReservationUseCase: CreateReservationUseCase = mockk()
    private val cancelReservationUseCase: CancelReservationUseCase = mockk()
    private val generateAnonymousFeedbackQrUseCase: GenerateAnonymousFeedbackQrUseCase = mockk()
    private val editReservationUseCase: EditReservationUseCase = mockk()
    private val sessionManager: SessionManager = mockk()

    private lateinit var viewModel: ReservationsViewModel
    private val testDispatcher = StandardTestDispatcher()
    private val sessionFlow = MutableStateFlow(Session("", AuthenticationRole.GUEST, "", "", "", false))

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        every { sessionManager.session } returns sessionFlow
        coEvery { getAvailableTimesUseCase(Unit) } returns Result.success(emptyList())
        coEvery { getTablesUseCase(any()) } returns Result.success(emptyList())
        
        viewModel = ReservationsViewModel(
            getReservationsUseCase,
            getAvailableTimesUseCase,
            getTablesUseCase,
            reservationsRepository,
            searchCustomersUseCase,
            createReservationUseCase,
            cancelReservationUseCase,
            generateAnonymousFeedbackQrUseCase,
            editReservationUseCase,
            sessionManager
        )
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial state should be correct`() = runTest {
        assertEquals(false, viewModel.currentState.isLoading)
        assertEquals(emptyList<ReservationsContract.ReservationListItem>(), viewModel.currentState.reservations)
    }

    @Test
    fun `Refresh intent should trigger reloading reservations`() = runTest {
        coEvery { getReservationsUseCase(Unit) } returns Result.success(emptyList())
        
        sessionFlow.value = Session("token", AuthenticationRole.CUSTOMER, "", "", "", true)
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.onIntent(ReservationsContract.Intent.Refresh)
        
     
        testDispatcher.scheduler.advanceUntilIdle()
        
        assertTrue(viewModel.currentState.hasLoadedReservations)
        assertEquals(false, viewModel.currentState.isLoading)
    }

    @Test
    fun `GetReservations failure should update state correctly`() = runTest {
        coEvery { getReservationsUseCase(Unit) } returns Result.failure(Exception("Error"))
        
        sessionFlow.value = Session("token", AuthenticationRole.CUSTOMER, "", "", "", true)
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
