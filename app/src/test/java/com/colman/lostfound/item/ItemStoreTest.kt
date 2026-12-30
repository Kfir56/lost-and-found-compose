package com.colman.lostfound.item

import org.junit.Assert.assertEquals
import org.junit.Test

class ItemStoreTest {
    private val backpack = Item(id = "101", title = "Backpack", phone = "050-0000001", location = "Library")
    private val card = Item(id = "102", title = "Card", phone = "050-0000002", location = "Cafeteria", returned = true)
    private val store = ItemStore(listOf(backpack, card))

    @Test
    fun `marking an item as returned changes only that item and keeps the order`() {
        store.setReturned(id = "101", returned = true)

        assertEquals(listOf(backpack.copy(returned = true), card), store.items)
    }

    @Test
    fun `an item can go back to not returned`() {
        store.setReturned(id = "102", returned = false)

        assertEquals(listOf(backpack, card.copy(returned = false)), store.items)
    }

    @Test
    fun `an id that no item has changes nothing`() {
        store.setReturned(id = "999", returned = true)

        assertEquals(listOf(backpack, card), store.items)
    }
}
