package com.example.testproxy.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class ItemListModel(
    val id: String,
    val name: String,
    val verified : Boolean,
    val shareUrl : String,
    val image: ImageUrl,
    val slug: String,
)