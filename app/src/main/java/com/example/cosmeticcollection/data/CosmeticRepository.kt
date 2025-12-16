package com.example.cosmeticcollection.data

import kotlinx.coroutines.flow.Flow

class CosmeticRepository(private val cosmeticItemDao: CosmeticItemDao) {

    val allItems: Flow<List<CosmeticItem>> = cosmeticItemDao.getAllItems()

    fun getItem(itemId: String): Flow<CosmeticItem?> {
        return cosmeticItemDao.getItemById(itemId)
    }

    suspend fun insertItem(item: CosmeticItem) {
        cosmeticItemDao.insertItem(item)
    }

    suspend fun updateItem(item: CosmeticItem) {
        cosmeticItemDao.updateItem(item)
    }

    suspend fun deleteItem(itemId: String) {
        cosmeticItemDao.deleteItemById(itemId)
    }
}