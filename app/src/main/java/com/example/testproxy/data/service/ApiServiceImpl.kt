package com.example.testproxy.data.service

import com.example.testproxy.data.network.NetworkRoutes
import com.example.testproxy.domain.model.DataLists
import com.example.testproxy.domain.model.ItemListModel
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class ApiServiceImpl(private val client : HttpClient): ApiService {
    override suspend fun getItemList(): List<ItemListModel> {
        val response: DataLists = client.get(NetworkRoutes.BASE_URL).body()
        return response.data.filterNotNull()
    }
}