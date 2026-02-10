package com.example.feature_details.presentation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.feature_details.domain.NewsItemPayLoad


@Composable
fun DetailEntryPoint(newsItem: NewsItemPayLoad,
                     onClick: () -> Unit) {
    DetailScreen(newsItem = newsItem, onBackClicked = onClick, modifier = Modifier)
}