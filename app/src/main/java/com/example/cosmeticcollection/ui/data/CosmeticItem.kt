// data/CosmeticItem.kt
package com.cosmeticcollection.data

/**
 * Модель данных для одного косметического продукта.
 */
data class CosmeticItem(
    val id: String = java.util.UUID.randomUUID().toString(),
    val name: String,
    val brand: String,
    val type: String, // Например, "Помада", "Тональный крем", "Тени"
    val purchaseDate: Long = System.currentTimeMillis(),
    val isFavorite: Boolean = false
)