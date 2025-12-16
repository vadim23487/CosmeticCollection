package com.example.cosmeticcollection

import android.app.Application
import com.example.cosmeticcollection.data.CosmeticCollectionDatabase
import com.example.cosmeticcollection.data.CosmeticRepository

class CosmeticApplication : Application() {
    val database: CosmeticCollectionDatabase by lazy { CosmeticCollectionDatabase.getDatabase(this) }
    val repository: CosmeticRepository by lazy { CosmeticRepository(database.cosmeticItemDao()) }
}