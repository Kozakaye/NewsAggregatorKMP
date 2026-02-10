package com.example.feature_details.domain

import kotlinx.serialization.Serializable

@Serializable
data class NewsItemPayLoad(
    val title: String,
    val description: String?,
    val articleUrl: String,
    val imageUrl: String?,
    val date: String,
    val source: String
)
