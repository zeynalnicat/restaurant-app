package com.example.greentasty.feature.dashboard.cart.data.repository

import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.model.NetworkResult
import com.example.greentasty.feature.dashboard.cart.data.model.CartResponseModel
import com.example.greentasty.feature.dashboard.cart.data.model.OrderDishResponseModel
import com.example.greentasty.feature.dashboard.cart.data.model.OrdersResponseModel
import com.example.greentasty.feature.dashboard.cart.data.network.CartApi
import com.example.greentasty.feature.dashboard.cart.domain.model.Order
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class CartRepositoryImplTest {

    private val api: CartApi = mockk()
    private lateinit var repository: CartRepositoryImpl

    @Before
    fun setUp() {
        repository = CartRepositoryImpl(api)
    }

    @Test
    fun `fetchOrders success should return CartModel`() = runTest {
        val response = CartResponseModel(
            notSubmitted = emptyList(),
            submitted = emptyList()
        )
        coEvery { api.fetchCart() } returns NetworkResult.Success(response)

        val result = repository.fetchOrders()

        assertTrue(result.isSuccess)
        assertEquals(0, result.getOrNull()?.draftOrders?.size)
    }

    @Test
    fun `fetchOrders failure should throw HttpException`() = runTest {
        coEvery { api.fetchCart() } returns NetworkResult.Failure("Error", 500)

        val result = repository.fetchOrders()

        assertTrue(result.isFailure)
        assertTrue(result.exceptionOrNull() is AppException.HttpException)
    }

    @Test
    fun `modifyQuantity success should return CartDishModel`() = runTest {
        val response = OrderDishResponseModel(
            itemId = "1", dishId = "plov", dishName = "Plov", dishImageUrl = "", 
            dishPrice = "10.0", weight = 400.0, dishQuantity = 2, status = null, expectedReadyTime = "15"
        )
        coEvery { api.modifyQuantity("res1", "item1", 2) } returns NetworkResult.Success(response)

        val result = repository.modifyQuantity("res1", "item1", 2)

        assertTrue(result.isSuccess)
        assertEquals(2, result.getOrNull()?.quantity)
    }

    @Test
    fun `submitOrder success should return OrderModel`() = runTest {
        val response = OrdersResponseModel(
            id = "ord1", reservationId = "res1", locationName = "Loc", locationId = "loc1",
            address = "", date = "2023-10-10", timeFrom = "10:00", tableNumber = 1, state = "SUBMITTED",
            dishItems = emptyList()
        )
        coEvery { api.submitOrder("res1") } returns NetworkResult.Success(response)

        val result = repository.submitOrder("res1")

        assertTrue(result.isSuccess)
        assertEquals("ord1", result.getOrNull()?.id)
    }

    @Test
    fun `cancelOrder success should return Unit`() = runTest {
        coEvery { api.cancelOrder("res1") } returns NetworkResult.Success(Unit)

        val result = repository.cancelOrder("res1")

        assertTrue(result.isSuccess)
    }

    @Test
    fun `editSubmittedOrder success should return OrderModel`() = runTest {
        val response = OrdersResponseModel(
            id = "ord1", reservationId = "res1", locationName = "Loc", locationId = "loc1",
            address = "", date = "2023-10-10", timeFrom = "10:00", tableNumber = 1, state = "SUBMITTED",
            dishItems = listOf(OrderDishResponseModel(dishPrice = "60.0", dishQuantity = 2))
        )
        coEvery { api.modifySubmittedOrder(any(), any()) } returns NetworkResult.Success(response)

        val result = repository.editSubmittedOrder("res1", Order(emptyList()))

        assertTrue(result.isSuccess)
        assertEquals(120.0, result.getOrNull()?.totalPrice ?: 0.0, 0.0)
    }
}
