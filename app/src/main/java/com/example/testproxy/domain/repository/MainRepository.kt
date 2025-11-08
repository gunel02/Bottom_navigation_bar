package com.example.testproxy.domain.repository

import com.example.testproxy.data.service.ApiService
import com.example.testproxy.domain.model.ItemListModel

class MainRepository(private val apiService: ApiService) {

    suspend fun getItems(): List<ItemListModel>{
        val response =  apiService.getItemList()
        return response
    }

}