package com.example.recyclerviewwithcompose.repository

import com.example.recyclerviewwithcompose.data.Item
import com.example.recyclerviewwithcompose.data.ItemDao
import kotlinx.coroutines.flow.Flow

class ItemRepository(private val itemDao: ItemDao) {

    fun getAllItems(): Flow<List<Item>> = itemDao.getAllItems()

    fun searchItems(query: String): Flow<List<Item>> = itemDao.searchItems(query)

    suspend fun insertItem(item: Item) = itemDao.insertItem(item)

    suspend fun deleteItem(item: Item) = itemDao.deleteItem(item)
}