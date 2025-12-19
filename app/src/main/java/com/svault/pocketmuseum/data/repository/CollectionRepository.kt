package com.svault.pocketmuseum.data.repository

import com.svault.pocketmuseum.data.local.CollectionDao
import com.svault.pocketmuseum.data.model.CollectionItem
import kotlinx.coroutines.flow.Flow

class CollectionRepository(private val dao: CollectionDao) {

    fun getAllCollections(): Flow<List<CollectionItem>> {
        return dao.getAllCollections()
    }

    suspend fun getCollectionById(id: Int): CollectionItem? {
        return dao.getCollectionById(id)
    }

    fun getCollectionsByCategory(category: String): Flow<List<CollectionItem>> {
        return dao.getCollectionsByCategory(category)
    }

    suspend fun insertCollection(item: CollectionItem) {
        dao.insertCollection(item)
    }

    suspend fun updateCollection(item: CollectionItem) {
        dao.updateCollection(item)
    }

    suspend fun deleteCollection(item: CollectionItem) {
        dao.deleteCollection(item)
    }

    suspend fun deleteCollectionById(id: Int) {
        dao.deleteCollectionById(id)
    }
}
