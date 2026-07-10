package org.example.project

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import org.example.project.presentation.articles.ArticlesViewModel
import org.example.project.presentation.main.MainScreen
import org.koin.compose.KoinContext
import org.koin.compose.viewmodel.koinViewModel

@Composable
@Preview
fun App() {
    KoinContext {
        MaterialTheme {
            val viewModel = koinViewModel<ArticlesViewModel>()
            MainScreen(viewModel)
        }
    }
}