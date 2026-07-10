package org.example.project.domain.usecase

import org.example.project.domain.model.Article
import org.example.project.domain.repository.ArticleRepository

class GetArticlesUseCase(private val repository: ArticleRepository) {
    suspend operator fun invoke(): List<Article> {
        return repository.getArticles()
    }
}
