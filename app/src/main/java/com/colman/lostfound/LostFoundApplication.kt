package com.colman.lostfound

import android.app.Application
import com.colman.lostfound.item.ItemStore
import com.colman.lostfound.item.sampleItems

/**
 * Android creates one Application when the app starts and keeps it until the app closes. The store lives here, so
 * every Activity gets the same items, and rotating the phone does not lose them.
 */
class LostFoundApplication : Application() {
    val itemStore = ItemStore(sampleItems)
}
