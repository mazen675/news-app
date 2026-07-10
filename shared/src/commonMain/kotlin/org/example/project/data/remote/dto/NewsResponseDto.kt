package org.example.project.data.remote.dto

import kotlinx.serialization.Serializable
import org.example.project.domain.model.Article
import org.example.project.domain.model.Source

@Serializable
data class NewsResponseDto(
    val status: String,
    val totalResults: Int,
    val articles: List<ArticleDto>
)

@Serializable
data class ArticleDto(
    val source: SourceDto,
    val author: String?,
    val title: String?,
    val description: String?,
    val url: String?,
    val urlToImage: String?,
    val publishedAt: String?,
    val content: String?
) {
    fun toDomain(): Article {
        return Article(
            source = source.toDomain(),
            author = author,
            title = title ?: "No Title",
            description = description,
            url = url ?: "",
            urlToImage = urlToImage,
            publishedAt = publishedAt ?: "",
            content = content
        )
    }
}

@Serializable
data class SourceDto(
    val id: String?,
    val name: String?
) {
    fun toDomain(): Source {
        return Source(
            id = id,
            name = name ?: "Unknown Source"
        )
    }
}
