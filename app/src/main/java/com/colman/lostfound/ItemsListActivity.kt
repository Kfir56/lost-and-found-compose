package com.colman.lostfound

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.colman.lostfound.list.ItemsListScreen
import com.colman.lostfound.ui.theme.LostFoundTheme

/** Screen 1, and the first one that opens. It connects the items list to the store. */
class ItemsListActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val store = (application as LostFoundApplication).itemStore
        setContent {
            LostFoundTheme {
                ItemsListScreen(
                    items = store.items,
                    onReturnedChange = { id, returned -> store.setReturned(id, returned) },
                )
            }
        }
    }
}
