package com.example.cosmeticcollection.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "cosmetic_items")
data class CosmeticItem(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val brand: String,
    val type: String,
    val imageUrl: String? = null,
    val isFavorite: Boolean = false
)