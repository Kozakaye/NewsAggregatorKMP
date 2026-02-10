package com.example.feature_home.domain

import com.example.feature_home.data.model.Article
import kotlinx.serialization.Serializable

@Serializable
data class NewsUI(
    val source: String,
    val title: String,
    val description: String?,
    val articleUrl: String,
    val imageUrl: String?,
    val date: String
)
fun Article.toUi(): NewsUI {
    return NewsUI(
        title = this.title,
        description = this.description,
        articleUrl = this.url,
        imageUrl = this.urlToImage,
        date = this.publishedAt,
        source = this.source.name
    )
}