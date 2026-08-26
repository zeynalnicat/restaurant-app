package com.example.greentasty.feature.dashboard.shared.data.mapper

import com.example.greentasty.feature.dashboard.shared.data.model.DishResponseModel
import com.example.greentasty.feature.dashboard.shared.domain.DishState
import org.junit.Assert.assertEquals
import org.junit.Test

class DishResponseMapperTest {

    @Test
    fun `toModel should map DishResponseModel to MenuDishModel correctly`() {
        val dto = DishResponseModel(
            id = "1",
            name = "Pizza",
            price = 15.0,
            weight = 450.0,
            imageUrl = "url",
            locationId = "loc1",
            category = "Italian",
            state = "ACTIVE"
        )
        
        val model = dto.toModel()
        
        assertEquals("1", model.id)
        assertEquals("Pizza", model.name)
        assertEquals(15.0, model.price, 0.0)
        assertEquals(450.0, model.weight, 0.0)
        assertEquals("url", model.imageUrl)
        assertEquals("loc1", model.locationId)
        assertEquals("Italian", model.category)
        assertEquals(DishState.ACTIVE, model.state)
    }

    @Test
    fun `toModel should map ON_STOP state correctly`() {
        val dto = DishResponseModel(state = "ON_STOP")
        val model = dto.toModel()
        assertEquals(DishState.ON_STOP, model.state)
    }
}
