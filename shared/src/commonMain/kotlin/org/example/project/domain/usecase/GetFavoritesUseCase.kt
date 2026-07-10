package org.example.project.domain.usecase

import kotlinx.coroutines.flow.Flow
import org.example.project.domain.model.Article
import org.example.project.domain.repository.ArticleRepository

class GetFavoritesUseCase(private val repository: ArticleRepository) {
    operator fun invoke(): Flow<List<Article>> {
        return repository.getFavorites()
    }
}
