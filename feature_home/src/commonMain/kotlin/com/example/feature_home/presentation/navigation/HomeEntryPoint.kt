package com.example.feature_home.presentation.navigation

import androidx.compose.runtime.Composable
import com.example.domain.domain.NewsEntity
import com.example.feature_home.domain.NewsUI
import com.example.feature_home.presentation.ui.MainScreen
import com.example.feature_home.presentation.viewmodel.MainViewModel

@Composable
fun HomeEntryPoint(
    viewModel: MainViewModel,
    onItemClicked: (NewsUI) -> Unit
) {
    MainScreen(
        onClick = { onItemClicked(it) },
        viewModel = viewModel
    )
}
