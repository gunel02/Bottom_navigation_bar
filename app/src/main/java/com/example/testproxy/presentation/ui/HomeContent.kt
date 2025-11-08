package com.example.testproxy.presentation.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.testproxy.data.KtorClient
import com.example.testproxy.data.service.ApiServiceImpl
import com.example.testproxy.domain.repository.MainRepository
import com.example.testproxy.presentation.viewmodel.MainViewModel
//
//@Composable
//fun AppHomeContent(viewModel: MainViewModel = androidx.lifecycle.viewmodel.compose.viewModel() { }){
//
//    val items = remember{DataProvider.itemList}
//
//
//    LazyColumn(
//        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
//    ) {
//        items(
//            itemData = items,
//            itemContent = {
//                AppListItem(musicItems = it)
//            }
//        )
//    }
//}
@Composable
fun AppHomeContent(
    viewModel: MainViewModel = androidx.lifecycle.viewmodel.compose.viewModel(
        factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val apiService = ApiServiceImpl(KtorClient.client)
                val repository = MainRepository(apiService)
                return MainViewModel(repository) as T
            }
        }
    )
) {
    val items by viewModel.items.collectAsState()

    LazyColumn(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
    ) {
        items(items) { item ->
            AppListItem(musicItems = item)
        }
    }
}