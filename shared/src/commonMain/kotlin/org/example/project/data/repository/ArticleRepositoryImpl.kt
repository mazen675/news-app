package org.example.project.data.repository

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.example.project.data.local.dao.ArticleDao
import org.example.project.data.local.entity.ArticleEntity
import org.example.project.data.remote.dto.NewsResponseDto
import org.example.project.domain.model.Article
import org.example.project.domain.repository.ArticleRepository
import org.example.project.BuildConfig

class ArticleRepositoryImpl(
    private val httpClient: HttpClient,
    private val articleDao: ArticleDao
) : ArticleRepository {
    private val apiKey = BuildConfig.API_KEY

    override suspend fun getArticles(): List<Article> {
        val response = httpClient.get("top-headlines?country=us&apiKey=${BuildConfig.API_KEY}")
        val newsResponse: NewsResponseDto = response.body()
        return newsResponse.articles.map { it.toDomain() }
    }

    override suspend fun addFavorite(article: Article) {
        articleDao.insertArticle(ArticleEntity.fromDomain(article))
    }

    override suspend fun removeFavorite(url: String) {
        articleDao.deleteArticleByUrl(url)
    }

    override fun getFavorites(): Flow<List<Article>> {
        return articleDao.getFavoriteArticles().map { list ->
            list.map { it.toDomain() }
        }
    }

    override fun isFavorite(url: String): Flow<Boolean> {
        return articleDao.isFavorite(url)
    }
}
