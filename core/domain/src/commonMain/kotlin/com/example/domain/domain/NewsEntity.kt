package com.example.domain.domain

data class NewsEntity(
    val source: String,
    val title: String,
    val description: String?,
    val articleUrl: String,
    val imageUrl: String?,
    val date: String
)