package com.svault.pocketmuseum.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.svault.pocketmuseum.data.model.CollectionItem

@Database(
    entities = [CollectionItem::class],
    version = 2,
    exportSchema = false
)
abstract class PocketMuseumDatabase : RoomDatabase() {
    abstract fun collectionDao(): CollectionDao

    companion object {
        @Volatile
        private var INSTANCE: PocketMuseumDatabase? = null

        fun getDatabase(context: Context): PocketMuseumDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    PocketMuseumDatabase::class.java,
                    "pocket_museum_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
