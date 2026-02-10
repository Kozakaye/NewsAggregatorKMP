package com.example.feature_home.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.feature_home.domain.NewsUI
import com.example.feature_home.domain.toUi
import com.example.feature_home.domain.usecases.NewsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel(
    private val newsUseCase: NewsUseCase
) : ViewModel() {
    private val _news = MutableStateFlow<List<NewsUI>>(emptyList())
    val news = _news.asStateFlow()

    init {
        getNews()
    }

    private fun getNews() {
        viewModelScope.launch {
            newsUseCase.getNews().collect { result ->
                result.fold(
                    onSuccess = { result ->
                        _news.value = result.map { it.toUi() }
                        println("WOW ${_news.value}")
                    },
                    onFailure = { error ->
                        println("WOW Something went wrong... ${error.message}")

                    }
                )

            }

        }
    }
}