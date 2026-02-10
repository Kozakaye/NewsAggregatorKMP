package com.example.feature_home.domain.usecases

import com.example.feature_home.data.model.Article
import com.example.feature_home.domain.NewsUI
import com.example.feature_home.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow

class GetNewsUseCase(
    val newsRepository: NewsRepository
) {
    suspend operator fun invoke(): Flow<Result<List<Article>>>{
        return newsRepository.getNews()
    }
}