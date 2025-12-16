package com.example.cosmeticcollection.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [CosmeticItem::class], version = 1, exportSchema = false)
abstract class CosmeticCollectionDatabase : RoomDatabase() {

    abstract fun cosmeticItemDao(): CosmeticItemDao

    companion object {
        @Volatile
        private var INSTANCE: CosmeticCollectionDatabase? = null

        fun getDatabase(context: Context): CosmeticCollectionDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    CosmeticCollectionDatabase::class.java,
                    "cosmetic_collection_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}