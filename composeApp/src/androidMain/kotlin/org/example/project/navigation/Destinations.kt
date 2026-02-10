package org.example.project.navigation

import androidx.navigation3.runtime.NavKey
import com.example.feature_details.domain.NewsItemPayLoad
import kotlinx.serialization.Serializable

@Serializable
internal sealed interface Destinations : NavKey {

    @Serializable
    data object HomeFeature : Destinations

    @Serializable
    data class DetailFeature (val newsItem: NewsItemPayLoad) : Destinations
}