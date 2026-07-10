package org.example.project.presentation.articles

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.project.domain.usecase.AddFavoriteUseCase
import org.example.project.domain.usecase.GetArticlesUseCase
import org.example.project.domain.usecase.GetFavoritesUseCase
import org.example.project.domain.usecase.RemoveFavoriteUseCase

class ArticlesViewModel(
    private val getArticlesUseCase: GetArticlesUseCase,
    private val addFavoriteUseCase: AddFavoriteUseCase,
    private val removeFavoriteUseCase: RemoveFavoriteUseCase,
    private val getFavoritesUseCase: GetFavoritesUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(ArticlesState())
    val state: StateFlow<ArticlesState> = _state.asStateFlow()

    init {
        observeFavorites()
        handleIntent(ArticlesIntent.LoadArticles)
    }

    fun handleIntent(intent: ArticlesIntent) {
        when (intent) {
            is ArticlesIntent.LoadArticles -> loadArticles()
            is ArticlesIntent.RefreshArticles -> loadArticles()
            is ArticlesIntent.ToggleFavorite -> {
                viewModelScope.launch {
                    if (intent.isFavorite) {
                        removeFavoriteUseCase(intent.article.url)
                    } else {
                        addFavoriteUseCase(intent.article)
                    }
                }
            }
        }
    }

    private fun observeFavorites() {
        viewModelScope.launch {
            getFavoritesUseCase().collect { favorites ->
                _state.update { it.copy(favoriteArticles = favorites) }
            }
        }
    }

    private fun loadArticles() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            try {
                val articles = getArticlesUseCase()
                _state.update { it.copy(isLoading = false, articles = articles) }
            } catch (e: Exception) {
                _state.update { it.copy(isLoading = false, error = e.message ?: "Unknown error occurred") }
            }
        }
    }
}
