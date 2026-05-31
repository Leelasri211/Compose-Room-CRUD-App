package com.example.recyclerviewwithcompose.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.example.recyclerviewwithcompose.data.Item
import com.example.recyclerviewwithcompose.data.ItemDatabase
import com.example.recyclerviewwithcompose.repository.ItemRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class ItemViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ItemRepository
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    @OptIn(ExperimentalCoroutinesApi::class)
    val items: StateFlow<List<Item>> = _searchQuery
        .debounce(300L)
        .flatMapLatest { query ->
            if (query.isBlank()) repository.getAllItems()
            else repository.searchItems(query)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        val dao = ItemDatabase.getDatabase(application).itemDao()
        repository = ItemRepository(dao)
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun addItem(name: String, cost: Double) {
        viewModelScope.launch {
            repository.insertItem(Item(name = name, cost = cost))
        }
    }

    fun deleteItem(item: Item) {
        viewModelScope.launch {
            repository.deleteItem(item)
        }
    }
}