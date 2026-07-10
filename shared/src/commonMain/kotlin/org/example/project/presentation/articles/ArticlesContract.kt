package org.example.project.presentation.articles

import org.example.project.domain.model.Article

data class ArticlesState(
    val isLoading: Boolean = false,
    val articles: List<Article> = emptyList(),
    val favoriteArticles: List<Article> = emptyList(),
    val error: String? = null
)

sealed interface ArticlesIntent {
    data object LoadArticles : ArticlesIntent
    data class RefreshArticles(val forceUpdate: Boolean = true) : ArticlesIntent
    data class ToggleFavorite(val article: Article, val isFavorite: Boolean) : ArticlesIntent
}
