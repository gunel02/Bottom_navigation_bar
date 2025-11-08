package com.example.testproxy.data.service

import com.example.testproxy.domain.model.ItemListModel

interface ApiService {
    suspend fun getItemList(): List<ItemListModel>
}