package org.example.project.presentation.articles

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import org.example.project.presentation.articles.components.ArticleItem

@Composable
fun ArticlesScreen(viewModel: ArticlesViewModel) {
    val state by viewModel.state.collectAsState()

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        if (state.isLoading) {
            CircularProgressIndicator()
        } else if (state.error != null) {
            Text(
                text = state.error ?: "Unknown Error",
                color = MaterialTheme.colorScheme.error
            )
        } else if (state.articles.isEmpty()) {
            Text(
                text = "No articles found.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                items(state.articles) { article ->
                    val isFavorite = state.favoriteArticles.any { it.url == article.url }
                    ArticleItem(
                        article = article,
                        isFavorite = isFavorite,
                        onToggleFavorite = {
                            viewModel.handleIntent(ArticlesIntent.ToggleFavorite(article, isFavorite))
                        }
                    )
                }
            }
        }
    }
}
