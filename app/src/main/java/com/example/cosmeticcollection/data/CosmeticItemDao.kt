package com.example.cosmeticcollection.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface CosmeticItemDao {

    @Query("SELECT * FROM cosmetic_items")
    fun getAllItems(): Flow<List<CosmeticItem>>

    @Query("SELECT * FROM cosmetic_items WHERE id = :itemId")
    fun getItemById(itemId: String): Flow<CosmeticItem?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItem(item: CosmeticItem)

    @Update
    suspend fun updateItem(item: CosmeticItem)

    @Query("DELETE FROM cosmetic_items WHERE id = :itemId")
    suspend fun deleteItemById(itemId: String)
}