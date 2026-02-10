package org.example.project.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.example.feature_details.domain.NewsItemPayLoad
import com.example.feature_details.presentation.DetailEntryPoint
import com.example.feature_home.presentation.navigation.HomeEntryPoint
import com.example.feature_home.presentation.viewmodel.MainViewModel
import org.example.project.mapper.toPayLoad

@Composable
fun AppNavGraph(
    viewModel: MainViewModel
) {
    val backStack = remember { mutableStateListOf<Any>(Destinations.HomeFeature) }

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = { key ->
            when (key) {
                is Destinations.HomeFeature -> NavEntry(key) {
                    HomeEntryPoint(viewModel = viewModel) { newsItem ->
                        backStack.add(Destinations.DetailFeature(newsItem.toPayLoad()))
                    }
                }

                is Destinations.DetailFeature -> NavEntry(key) {
                    println("NEWS ARE:::::::::::::" + key.newsItem)
                    DetailEntryPoint(
                        newsItem = key.newsItem
                    ) {
                        backStack.removeLastOrNull()
                    }
                }

                else -> NavEntry(Unit) {
                    Text("Unknown server")
                }
            }
        }
    )
}