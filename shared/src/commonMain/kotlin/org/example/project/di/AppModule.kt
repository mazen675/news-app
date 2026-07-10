package org.example.project.di

import org.example.project.data.local.AppDatabase
import org.example.project.data.local.dao.ArticleDao
import org.example.project.data.repository.ArticleRepositoryImpl
import org.example.project.domain.repository.ArticleRepository
import org.example.project.domain.usecase.AddFavoriteUseCase
import org.example.project.domain.usecase.GetArticlesUseCase
import org.example.project.domain.usecase.GetFavoritesUseCase
import org.example.project.domain.usecase.RemoveFavoriteUseCase
import org.example.project.presentation.articles.ArticlesViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration
val appModule = module {
    single<ArticleDao> { get<AppDatabase>().articleDao() }
    single<ArticleRepository> { ArticleRepositoryImpl(get(), get()) }
    factory { GetArticlesUseCase(get()) }
    factory { AddFavoriteUseCase(get()) }
    factory { RemoveFavoriteUseCase(get()) }
    factory { GetFavoritesUseCase(get()) }
    viewModel { ArticlesViewModel(get(), get(), get(), get()) }
}



fun initKoin(appDeclaration: KoinAppDeclaration = {}) {
    startKoin {
        appDeclaration()
        modules(
            appModule,
            networkModule,
            org.example.project.data.local.databaseModule
        )
    }
}
