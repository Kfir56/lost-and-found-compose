package com.colman.lostfound.item

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

/**
 * The items, in memory only. The whole app shares one store (see LostFoundApplication).
 *
 * Screens can read [items] but only the functions here can change it. Each change puts a new list in the state,
 * and that is what makes Compose draw the screens again.
 */
class ItemStore(initialItems: List<Item>) {
    var items: List<Item> by mutableStateOf(initialItems)
        private set

    /** Sets the returned status of the item with this [id]. The other items stay as they are. */
    fun setReturned(id: String, returned: Boolean) {
        items = items.map { item -> if (item.id == id) item.copy(returned = returned) else item }
    }
}
