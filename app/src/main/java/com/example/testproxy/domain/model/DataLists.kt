package com.example.testproxy.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class DataLists(
    val data : List<ItemListModel?>
)