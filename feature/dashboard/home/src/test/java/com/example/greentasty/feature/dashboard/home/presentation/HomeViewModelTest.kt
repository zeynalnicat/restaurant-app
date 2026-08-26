package com.example.greentasty.feature.dashboard.home.presentation

import android.util.Log
import com.example.greentasty.core.common.pagination.Page
import com.example.greentasty.feature.dashboard.home.domain.usecase.FetchLocationsUseCase
import com.example.greentasty.feature.dashboard.home.domain.usecase.FetchPopularDishUseCase
import com.example.greentasty.feature.dashboard.menu.domain.usecase.FetchDishDetailByIdUseCase
import com.example.greentasty.feature.dashboard.shared.domain.DishDetailsModel
import com.example.greentasty.feature.dashboard.shared.domain.DishState
import com.example.greentasty.feature.dashboard.shared.domain.LocationModel
import com.example.greentasty.feature.dashboard.shared.domain.MenuDishModel
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkStatic
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    private val fetchPopularDishUseCase: FetchPopularDishUseCase = mockk()
    private val fetchLocationsUseCase: FetchLocationsUseCase = mockk()
    private val fetchDishDetailByIdUseCase: FetchDishDetailByIdUseCase = mockk()

    private lateinit var viewModel: HomeViewModel
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        mockkStatic(Log::class)
        every { Log.i(any(), any()) } returns 0
        every { Log.e(any(), any()) } returns 0

        Dispatchers.setMain(testDispatcher)
        viewModel = HomeViewModel(
            fetchPopularDishUseCase,
            fetchLocationsUseCase,
            fetchDishDetailByIdUseCase
        )
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    private val dishItem = MenuDishModel(
        id = "1",
        name = "Pizza",
        price = 10.0,
        imageUrl = "",
        weight = 500.0,
        locationId = "loc1",
        state = DishState.ACTIVE
    )

    private val location = LocationModel(
        id = "loc1",
        name = "Restaurant A",
        address = "Address 1",
        description = "Desc",
        totalCapacity = 10,
        averageOccupancy = 5.0,
        rating = 4.5,
        imageUrl = ""
    )

    @Test
    fun `initial state is correct`() = runTest {
        val state = viewModel.currentState
        assertTrue(state.popularDishes.items.isEmpty())
        assertTrue(state.locations.isEmpty())
    }

    @Test
    fun `FetchPopularDishes intent loads popular dishes`() = runTest {
        val page = Page(
            items = listOf(dishItem),
            page = 0,
            totalPages = 1,
            isLast = true
        )
        coEvery { fetchPopularDishUseCase(any()) } returns Result.success(page)

        viewModel.onIntent(HomeContract.Intent.FetchPopularDishes)
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.currentState
        assertEquals(1, state.popularDishes.items.size)
        assertEquals("Pizza", state.popularDishes.items[0].name)
        assertTrue(state.popularDishes.isLast)
    }

    @Test
    fun `FetchLocations intent loads locations`() = runTest {
        coEvery { fetchLocationsUseCase(Unit) } returns Result.success(listOf(location))

        viewModel.onIntent(HomeContract.Intent.FetchLocations)
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.currentState
        assertEquals(1, state.locations.size)
        assertEquals("Restaurant A", state.locations[0].name)
    }

    @Test
    fun `SelectDish intent fetches dish details`() = runTest {
        val dishDetails = DishDetailsModel.mock.copy(id = "1", name = "Pizza")
        coEvery { fetchDishDetailByIdUseCase(any()) } returns Result.success(dishDetails)

        viewModel.onIntent(HomeContract.Intent.SelectDish("1"))
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.currentState
        assertEquals("1", state.selectedDishId)
        assertEquals("Pizza", state.selectedDish.name)
    }

    @Test
    fun `Refresh intent clears and reloads data`() = runTest {
        // Mock responses for initial load and refresh
        val page = Page(listOf(dishItem), 0, 1, true)
        coEvery { fetchPopularDishUseCase(any()) } returns Result.success(page)
        coEvery { fetchLocationsUseCase(Unit) } returns Result.success(listOf(location))

        // Initial load
        viewModel.onIntent(HomeContract.Intent.FetchPopularDishes)
        viewModel.onIntent(HomeContract.Intent.FetchLocations)
        testDispatcher.scheduler.advanceUntilIdle()
        
        assertEquals(1, viewModel.currentState.popularDishes.items.size)

        // Then refresh
        viewModel.onIntent(HomeContract.Intent.Refresh)
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.currentState
        assertEquals(1, state.popularDishes.items.size)
        assertEquals(1, state.locations.size)
    }
}
