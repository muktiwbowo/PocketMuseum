package com.svault.pocketmuseum.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.svault.pocketmuseum.data.model.CollectionItem
import com.svault.pocketmuseum.data.repository.CollectionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CollectionViewModel(
    private val repository: CollectionRepository
) : ViewModel() {

    val collections: StateFlow<List<CollectionItem>> = repository.getAllCollections()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    fun setSelectedCategory(category: String) {
        _selectedCategory.value = category
    }

    fun getFilteredCollections(): List<CollectionItem> {
        val currentCollections = collections.value
        return if (_selectedCategory.value == "All") {
            currentCollections
        } else {
            currentCollections.filter { it.category == _selectedCategory.value }
        }
    }

    fun insertCollection(
        name: String,
        description: String,
        category: String,
        dateAcquired: String,
        imagePath: String? = null
    ) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val gradientType = when (category) {
                    "Art" -> 3
                    "Book" -> 6
                    "Tech" -> 4
                    "Nature" -> 5
                    "Vintage" -> 7
                    else -> 1
                }

                val item = CollectionItem(
                    name = name,
                    description = description,
                    category = category,
                    dateAcquired = dateAcquired,
                    gradientType = gradientType,
                    imagePath = imagePath
                )
                repository.insertCollection(item)
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun deleteCollection(id: Int) {
        viewModelScope.launch {
            repository.deleteCollectionById(id)
        }
    }

    fun getCollectionById(id: Int, callback: (CollectionItem?) -> Unit) {
        viewModelScope.launch {
            val item = repository.getCollectionById(id)
            callback(item)
        }
    }
}
