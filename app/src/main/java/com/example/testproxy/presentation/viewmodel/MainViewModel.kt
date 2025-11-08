package com.example.testproxy.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.testproxy.domain.model.ItemListModel
import com.example.testproxy.domain.repository.MainRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel(
    private val repository: MainRepository
) : ViewModel() {
    private val _items = MutableStateFlow<List<ItemListModel>>(emptyList())
    val items = _items.asStateFlow()

    init{
        fetchItems()
    }

    fun fetchItems(){
        viewModelScope.launch {
            try{
                val data = repository.getItems()
                _items.value = data
            }catch (e:Exception){
                e.printStackTrace()
            }
        }
    }
}