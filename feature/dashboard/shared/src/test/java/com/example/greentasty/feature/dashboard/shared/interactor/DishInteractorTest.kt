package com.example.greentasty.feature.dashboard.shared.interactor

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class DishInteractorTest {

    private lateinit var interactor: DishInteractor

    @Before
    fun setUp() {
        interactor = DishInteractor()
    }

    @Test
    fun `addMenu should add dish to list`() {
        interactor.addMenu("dish1", 2)
        
        assertEquals(1, interactor.menu.value.size)
        assertEquals("dish1", interactor.menu.value.first().dishId)
        assertEquals(2, interactor.menu.value.first().count)
    }

    @Test
    fun `existInMenu should return true if dish exists`() {
        interactor.addMenu("dish1", 2)
        
        assertTrue(interactor.existInMenu("dish1"))
        assertFalse(interactor.existInMenu("dish2"))
    }

    @Test
    fun `updateMenu should update quantity of existing dish`() {
        interactor.addMenu("dish1", 2)
        interactor.updateMenu("dish1", 5)
        
        assertEquals(5, interactor.menu.value.first().count)
    }

    @Test
    fun `reset should clear menu`() {
        interactor.addMenu("dish1", 2)
        interactor.reset()
        
        assertTrue(interactor.menu.value.isEmpty())
    }
}
