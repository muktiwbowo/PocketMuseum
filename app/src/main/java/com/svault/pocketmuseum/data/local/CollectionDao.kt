package com.svault.pocketmuseum.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.svault.pocketmuseum.data.model.CollectionItem
import kotlinx.coroutines.flow.Flow

@Dao
interface CollectionDao {
    @Query("SELECT * FROM collection_items ORDER BY id DESC")
    fun getAllCollections(): Flow<List<CollectionItem>>

    @Query("SELECT * FROM collection_items WHERE id = :id")
    suspend fun getCollectionById(id: Int): CollectionItem?

    @Query("SELECT * FROM collection_items WHERE category = :category ORDER BY id DESC")
    fun getCollectionsByCategory(category: String): Flow<List<CollectionItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCollection(item: CollectionItem)

    @Update
    suspend fun updateCollection(item: CollectionItem)

    @Delete
    suspend fun deleteCollection(item: CollectionItem)

    @Query("DELETE FROM collection_items WHERE id = :id")
    suspend fun deleteCollectionById(id: Int)
}
