package org.example.project.mapper

import com.example.feature_details.domain.NewsItemPayLoad
import com.example.feature_home.domain.NewsUI

fun NewsUI.toPayLoad(): NewsItemPayLoad {
    return NewsItemPayLoad(
        title = this.title,
        description = this.description,
        articleUrl = this.articleUrl,
        imageUrl = this.imageUrl,
        date = this.date,
        source = this.source
    )
}