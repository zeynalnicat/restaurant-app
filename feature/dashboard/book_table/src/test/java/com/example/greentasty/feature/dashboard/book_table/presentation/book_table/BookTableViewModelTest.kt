package com.example.greentasty.feature.dashboard.book_table.presentation.book_table

import com.example.greentasty.feature.dashboard.book_table.domain.model.ConfirmedReservationModel
import com.example.greentasty.feature.dashboard.book_table.domain.model.LocationModel
import com.example.greentasty.feature.dashboard.book_table.domain.model.TableModel
import com.example.greentasty.feature.dashboard.book_table.domain.usecase.CancelReservationUseCase
import com.example.greentasty.feature.dashboard.book_table.domain.usecase.EditReservationUseCase
import com.example.greentasty.feature.dashboard.book_table.domain.usecase.FetchRestaurantLocationsUseCase
import com.example.greentasty.feature.dashboard.book_table.domain.usecase.MakeReservationUseCase
import com.example.greentasty.feature.dashboard.book_table.domain.usecase.SearchAvailableTablesUseCase
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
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
class BookTableViewModelTest {

    private val fetchLocationsUseCase: FetchRestaurantLocationsUseCase = mockk()
    private val searchTablesUseCase: SearchAvailableTablesUseCase = mockk()
    private val makeReservationUseCase: MakeReservationUseCase = mockk()
    private val cancelReservationUseCase: CancelReservationUseCase = mockk()
    private val editReservationUseCase: EditReservationUseCase = mockk()

    private lateinit var viewModel: BookTableViewModel
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        coEvery { fetchLocationsUseCase(Unit) } returns Result.success(emptyList())
        viewModel = BookTableViewModel(
            fetchLocationsUseCase,
            searchTablesUseCase,
            makeReservationUseCase,
            cancelReservationUseCase,
            editReservationUseCase
        )
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial state should fetch locations`() = runTest {
        val locations = listOf(LocationModel("1", "Location 1"))
        coEvery { fetchLocationsUseCase(Unit) } returns Result.success(locations)

        // Re-init to trigger fetchLocations in init block
        viewModel = BookTableViewModel(
            fetchLocationsUseCase,
            searchTablesUseCase,
            makeReservationUseCase,
            cancelReservationUseCase,
            editReservationUseCase
        )
        
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(locations, viewModel.currentState.locations)
    }

    @Test
    fun `LocationChanged intent should update selected location`() = runTest {
        val location = LocationModel("1", "Location 1")
        
        viewModel.onIntent(BookTableContract.Intent.LocationChanged(location))
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(location, viewModel.currentState.selectedLocation)
    }

    @Test
    fun `FindTable intent should update loading state then show results`() = runTest {
        coEvery { searchTablesUseCase(any()) } returns Result.success(emptyList())

        viewModel.onIntent(BookTableContract.Intent.FindTable)
        
        testDispatcher.scheduler.advanceUntilIdle()

        assertFalse(viewModel.currentState.isLoading)
        assertTrue(viewModel.currentState.isSearchPerformed)
        assertEquals(emptyList<TableModel>(), viewModel.currentState.tables)
    }

    @Test
    fun `MakeReservation success should update confirmedReservation`() = runTest {
        val confirmedReservation = mockk<ConfirmedReservationModel>()
        coEvery { makeReservationUseCase(any()) } returns Result.success(confirmedReservation)
        
        // Mocking requirements for makeReservation()
        viewModel.onIntent(BookTableContract.Intent.SelectSlot(mockk(relaxed = true), mockk(relaxed = true)))
        viewModel.onIntent(BookTableContract.Intent.LocationChanged(mockk(relaxed = true)))
        
        viewModel.onIntent(BookTableContract.Intent.MakeReservation)
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(confirmedReservation, viewModel.currentState.confirmedReservation)
        assertFalse(viewModel.currentState.isLoading)
    }

    @Test
    fun `CancelReservation success should clear confirmed reservation`() = runTest {
        coEvery { cancelReservationUseCase(any()) } returns Result.success(Unit)

        viewModel.onIntent(BookTableContract.Intent.CancelReservation("res_id"))
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(null, viewModel.currentState.confirmedReservation)
        assertFalse(viewModel.currentState.isReservationModalVisible)
    }
}
