package org.example.project.domain.repository

import kotlinx.coroutines.flow.Flow
import org.example.project.domain.model.Article

interface ArticleRepository {
    suspend fun getArticles(): List<Article>
    suspend fun addFavorite(article: Article)
    suspend fun removeFavorite(url: String)
    fun getFavorites(): Flow<List<Article>>
    fun isFavorite(url: String): Flow<Boolean>
}
