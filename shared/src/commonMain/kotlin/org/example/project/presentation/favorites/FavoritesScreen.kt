package org.example.project.presentation.favorites

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import org.example.project.presentation.articles.ArticlesIntent
import org.example.project.presentation.articles.ArticlesViewModel
import org.example.project.presentation.articles.components.ArticleItem

@Composable
fun FavoritesScreen(viewModel: ArticlesViewModel) {
    val state by viewModel.state.collectAsState()

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        if (state.favoriteArticles.isEmpty()) {
            Text(
                text = "No favorites yet.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                items(state.favoriteArticles) { article ->
                    ArticleItem(
                        article = article,
                        isFavorite = true,
                        onToggleFavorite = {
                            viewModel.handleIntent(ArticlesIntent.ToggleFavorite(article, true))
                        }
                    )
                }
            }
        }
    }
}
