package com.colman.lostfound.item

/** One reported item. All its text is what the user typed. */
data class Item(
    val id: String,
    val title: String,
    val phone: String,
    val location: String,
    val returned: Boolean = false,
)
