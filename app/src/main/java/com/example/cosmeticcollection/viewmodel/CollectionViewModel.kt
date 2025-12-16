package com.example.cosmeticcollection.viewmodel

import androidx.lifecycle.*
import com.example.cosmeticcollection.data.CosmeticItem
import com.example.cosmeticcollection.data.CosmeticRepository
import kotlinx.coroutines.launch

class CollectionViewModel(private val repository: CosmeticRepository) : ViewModel() {

    private val allItems: LiveData<List<CosmeticItem>> = repository.allItems.asLiveData()
    private var showFavoritesOnly = false

    private val _collection = MediatorLiveData<List<CosmeticItem>>()
    val collection: LiveData<List<CosmeticItem>> get() = _collection

    val favoriteCollection: LiveData<List<CosmeticItem>> = allItems.map { list ->
        list.filter { it.isFavorite }
    }

    init {
        _collection.addSource(allItems) { updateCollection() }
    }

    private fun updateCollection() {
        val items = allItems.value ?: emptyList()
        _collection.value = if (showFavoritesOnly) {
            items.filter { it.isFavorite }
        } else {
            items
        }
    }

    fun toggleFilter() {
        showFavoritesOnly = !showFavoritesOnly
        updateCollection()
    }

    fun isShowingFavorites(): Boolean {
        return showFavoritesOnly
    }

    fun getItem(itemId: String): LiveData<CosmeticItem?> {
        return repository.getItem(itemId).asLiveData()
    }

    fun addItem(item: CosmeticItem) {
        viewModelScope.launch {
            repository.insertItem(item)
        }
    }

    fun updateItem(item: CosmeticItem) {
        viewModelScope.launch {
            repository.updateItem(item)
        }
    }

    fun deleteItem(itemId: String) {
        viewModelScope.launch {
            repository.deleteItem(itemId)
        }
    }

    fun toggleFavorite(item: CosmeticItem) {
        viewModelScope.launch {
            repository.updateItem(item.copy(isFavorite = !item.isFavorite))
        }
    }
}
