package com.example.testproxy.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class ImageUrl(
    val url: String,
    val small: String
)