package com.example.greentasty.feature.dashboard.cart.presentation

import com.example.greentasty.core.common.AuthenticationRole
import com.example.greentasty.core.database.Session
import com.example.greentasty.core.database.SessionManager
import com.example.greentasty.feature.dashboard.cart.domain.model.CartDishModel
import com.example.greentasty.feature.dashboard.cart.domain.model.CartModel
import com.example.greentasty.feature.dashboard.cart.domain.model.OrderModel
import com.example.greentasty.feature.dashboard.cart.domain.model.OrderStatus
import com.example.greentasty.feature.dashboard.cart.domain.usecase.CancelOrderUseCase
import com.example.greentasty.feature.dashboard.cart.domain.usecase.ChangeItemQuantityUseCase
import com.example.greentasty.feature.dashboard.cart.domain.usecase.DeleteDishUseCase
import com.example.greentasty.feature.dashboard.cart.domain.usecase.EditSubmittedOrderUseCase
import com.example.greentasty.feature.dashboard.cart.domain.usecase.GetOrdersUseCase
import com.example.greentasty.feature.dashboard.cart.domain.usecase.SubmitOrderUseCase
import com.example.greentasty.feature.dashboard.shared.interactor.DishInteractor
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
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CartViewModelTest {

    private val getOrdersUseCase: GetOrdersUseCase = mockk()
    private val changeItemQuantityUseCase: ChangeItemQuantityUseCase = mockk()
    private val deleteDishUseCase: DeleteDishUseCase = mockk()
    private val submitOrderUseCase: SubmitOrderUseCase = mockk()
    private val cancelOrderUseCase: CancelOrderUseCase = mockk()
    private val editSubmittedOrderUseCase: EditSubmittedOrderUseCase = mockk()
    private val sessionManager: SessionManager = mockk()
    private val dishInteractor: DishInteractor = mockk(relaxed = true)

    private lateinit var viewModel: CartViewModel
    private val testDispatcher = StandardTestDispatcher()
    private val sessionFlow = MutableStateFlow(Session("", AuthenticationRole.GUEST, "", "", "", false, null))

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        every { sessionManager.session } returns sessionFlow
        
        coEvery { getOrdersUseCase(Unit) } returns Result.success(CartModel.EMPTY)
        
        viewModel = CartViewModel(
            getOrdersUseCase,
            changeItemQuantityUseCase,
            deleteDishUseCase,
            submitOrderUseCase,
            cancelOrderUseCase,
            editSubmittedOrderUseCase,
            sessionManager,
            dishInteractor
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
        assertEquals(CartModel.EMPTY, viewModel.currentState.cart)
    }

    @Test
    fun `session authorized should fetch orders`() = runTest {
        val cartModel = CartModel(
            draftOrders = listOf(OrderModel.empty.copy(reservationId = "res1")),
            submittedOrders = emptyList()
        )
        coEvery { getOrdersUseCase(Unit) } returns Result.success(cartModel)
        
        sessionFlow.value = Session("token", AuthenticationRole.CUSTOMER, "", "", "", true, "EMAIL")
        advanceUntilIdle()

        assertEquals(cartModel, viewModel.currentState.cart)
        coVerify { getOrdersUseCase(Unit) }
    }

    @Test
    fun `FetchOrders with reservationId should filter results`() = runTest {
        val res1 = OrderModel.empty.copy(reservationId = "res1")
        val res2 = OrderModel.empty.copy(reservationId = "res2")
        val cartModel = CartModel(
            draftOrders = listOf(res1),
            submittedOrders = listOf(res2)
        )
        coEvery { getOrdersUseCase(Unit) } returns Result.success(cartModel)

        viewModel.onIntent(CartContract.Intent.FetchOrders("res1"))
        advanceUntilIdle()

        assertEquals("res1", viewModel.currentState.filterByReservationId)
        assertEquals(1, viewModel.currentState.cart.draftOrders.size)
        assertTrue(viewModel.currentState.cart.submittedOrders.isEmpty())
    }

    @Test
    fun `IncrementQuantity should call use case and update state`() = runTest {
        val dish = CartDishModel.mock.copy(id = "dish1", quantity = 1, price = 10.0)
        val order = OrderModel.empty.copy(reservationId = "res1", items = listOf(dish), totalPrice = 10.0)
        val cartModel = CartModel(draftOrders = listOf(order), submittedOrders = emptyList())
        
        coEvery { getOrdersUseCase(Unit) } returns Result.success(cartModel)
        sessionFlow.value = Session("token", AuthenticationRole.CUSTOMER, "", "", "", true, "EMAIL")
        advanceUntilIdle()

        coEvery { changeItemQuantityUseCase(any()) } returns Result.success(dish.copy(quantity = 2))

        viewModel.onIntent(CartContract.Intent.IncrementQuantity("res1", "dish1"))
        advanceUntilIdle()

        val updatedOrder = viewModel.currentState.cart.draftOrders.first()
        assertEquals(2, updatedOrder.items.first().quantity)
        assertEquals(20.0, updatedOrder.totalPrice, 0.0)
    }

    @Test
    fun `DeleteDish should update state or cancel order if last dish`() = runTest {
        val dish = CartDishModel.mock.copy(id = "dish1")
        val order = OrderModel.empty.copy(reservationId = "res1", items = listOf(dish))
        val cartModel = CartModel(draftOrders = listOf(order), submittedOrders = emptyList())
        
        coEvery { getOrdersUseCase(Unit) } returns Result.success(cartModel)
        sessionFlow.value = Session("token", AuthenticationRole.CUSTOMER, "", "", "", true, "EMAIL")
        advanceUntilIdle()

        coEvery { deleteDishUseCase(any()) } returns Result.success(Unit)
        coEvery { cancelOrderUseCase(any()) } returns Result.success(Unit)

        viewModel.onIntent(CartContract.Intent.DeleteDish("res1", "dish1"))
        advanceUntilIdle()

        assertTrue(viewModel.currentState.cart.draftOrders.isEmpty())
        coVerify { cancelOrderUseCase(any()) }
    }

    @Test
    fun `SubmitOrder success should move draft to submitted`() = runTest {
        val order = OrderModel.empty.copy(reservationId = "res1")
        val cartModel = CartModel(draftOrders = listOf(order), submittedOrders = emptyList())
        
        coEvery { getOrdersUseCase(Unit) } returns Result.success(cartModel)
        sessionFlow.value = Session("token", AuthenticationRole.CUSTOMER, "", "", "", true, "EMAIL")
        advanceUntilIdle()

        val submittedOrder = order.copy(status = OrderStatus.SUBMITTED)
        coEvery { submitOrderUseCase(any()) } returns Result.success(submittedOrder)

        viewModel.onIntent(CartContract.Intent.SubmitOrder("res1"))
        advanceUntilIdle()

        assertTrue(viewModel.currentState.cart.draftOrders.isEmpty())
        assertEquals(1, viewModel.currentState.cart.submittedOrders.size)
        assertEquals(OrderStatus.SUBMITTED, viewModel.currentState.cart.submittedOrders.first().status)
    }

    @Test
    fun `CancelOrder success should remove order from state`() = runTest {
        val order = OrderModel.empty.copy(reservationId = "res1")
        val cartModel = CartModel(draftOrders = emptyList(), submittedOrders = listOf(order))
        
        coEvery { getOrdersUseCase(Unit) } returns Result.success(cartModel)
        sessionFlow.value = Session("token", AuthenticationRole.CUSTOMER, "", "", "", true, "EMAIL")
        advanceUntilIdle()

        coEvery { cancelOrderUseCase(any()) } returns Result.success(Unit)

        viewModel.onIntent(CartContract.Intent.CancelOrder("res1"))
        advanceUntilIdle()

        assertTrue(viewModel.currentState.cart.submittedOrders.isEmpty())
    }

    @Test
    fun `EditPreOrder should set selected order`() = runTest {
        val order = OrderModel.empty.copy(reservationId = "res1")
        val cartModel = CartModel(draftOrders = emptyList(), submittedOrders = listOf(order))
        
        coEvery { getOrdersUseCase(Unit) } returns Result.success(cartModel)
        sessionFlow.value = Session("token", AuthenticationRole.CUSTOMER, "", "", "", true, "EMAIL")
        advanceUntilIdle()

        viewModel.onIntent(CartContract.Intent.EditPreOrder("res1"))
        advanceUntilIdle()

        assertEquals(order, viewModel.currentState.selectedPreOrder)
    }

    @Test
    fun `ModifyQuantity should update pre-order and call use case`() = runTest {
        val dish = CartDishModel.mock.copy(dishId = "dish1", quantity = 1, price = 10.0)
        val order = OrderModel.empty.copy(reservationId = "res1", items = listOf(dish), totalPrice = 10.0)
        val cartModel = CartModel(draftOrders = emptyList(), submittedOrders = listOf(order))
        
        coEvery { getOrdersUseCase(Unit) } returns Result.success(cartModel)
        sessionFlow.value = Session("token", AuthenticationRole.CUSTOMER, "", "", "", true, "EMAIL")
        advanceUntilIdle()

        viewModel.onIntent(CartContract.Intent.EditPreOrder("res1"))
        advanceUntilIdle()

        coEvery { editSubmittedOrderUseCase(any()) } returns Result.success(OrderModel.empty)

        viewModel.onIntent(CartContract.Intent.ModifyQuantity("res1", "dish1", 1))
        advanceUntilIdle()

        assertEquals(2, viewModel.currentState.selectedPreOrder?.items?.first()?.quantity)
        assertEquals(20.0, viewModel.currentState.selectedPreOrder?.totalPrice ?: 0.0, 0.0)
    }

    @Test
    fun `AddDish should sync with interactor and navigate`() = runTest {
        val dish = CartDishModel.mock.copy(dishId = "dish1", quantity = 2)
        val order = OrderModel.empty.copy(reservationId = "res1", items = listOf(dish))
        val cartModel = CartModel(draftOrders = listOf(order), submittedOrders = emptyList())
        
        coEvery { getOrdersUseCase(Unit) } returns Result.success(cartModel)
        sessionFlow.value = Session("token", AuthenticationRole.CUSTOMER, "", "", "", true, "EMAIL")
        advanceUntilIdle()

        every { dishInteractor.existInMenu("dish1") } returns false

        viewModel.onIntent(CartContract.Intent.AddDish("res1", "loc1"))
        advanceUntilIdle()

        coVerify { dishInteractor.addMenu("dish1", 2) }
        // Verify effect if needed
    }
}
