package com.example.feature_home.domain.repository

import com.example.feature_home.data.model.Article
import kotlinx.coroutines.flow.Flow

interface NewsRepository {
    suspend fun getNews(): Flow<Result<List<Article>>>
}