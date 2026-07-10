package org.example.project.presentation.main

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.example.project.presentation.articles.ArticlesScreen
import org.example.project.presentation.articles.ArticlesViewModel
import org.example.project.presentation.favorites.FavoritesScreen

enum class BottomTab {
    Home, Favorites
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(viewModel: ArticlesViewModel) {
    var currentTab by remember { mutableStateOf(BottomTab.Home) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { 
                    Text(
                        text = if (currentTab == BottomTab.Home) "Top Headlines" else "Favorites", 
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold
                        )
                    ) 
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.95f),
                    titleContentColor = MaterialTheme.colorScheme.onSurface
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = androidx.compose.ui.graphics.Color.White,
                contentColor = androidx.compose.ui.graphics.Color.Black,
                tonalElevation = 8.dp
            ) {
                NavigationBarItem(
                    selected = currentTab == BottomTab.Home,
                    onClick = { currentTab = BottomTab.Home },
                    icon = { 
                        Icon(
                            imageVector = if (currentTab == BottomTab.Home) Icons.Filled.Home else Icons.Outlined.Home, 
                            contentDescription = "Home"
                        ) 
                    },
                    label = { 
                        Text(
                            text = "Home", 
                            fontWeight = if (currentTab == BottomTab.Home) FontWeight.Bold else FontWeight.Normal
                        ) 
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = androidx.compose.ui.graphics.Color.White,
                        selectedTextColor = androidx.compose.ui.graphics.Color.Black,
                        indicatorColor = androidx.compose.ui.graphics.Color.Black,
                        unselectedIconColor = androidx.compose.ui.graphics.Color.Gray,
                        unselectedTextColor = androidx.compose.ui.graphics.Color.Gray
                    )
                )
                NavigationBarItem(
                    selected = currentTab == BottomTab.Favorites,
                    onClick = { currentTab = BottomTab.Favorites },
                    icon = { 
                        Icon(
                            imageVector = if (currentTab == BottomTab.Favorites) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder, 
                            contentDescription = "Favorites"
                        ) 
                    },
                    label = { 
                        Text(
                            text = "Favorites", 
                            fontWeight = if (currentTab == BottomTab.Favorites) FontWeight.Bold else FontWeight.Normal
                        ) 
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = androidx.compose.ui.graphics.Color.White,
                        selectedTextColor = androidx.compose.ui.graphics.Color.Black,
                        indicatorColor = androidx.compose.ui.graphics.Color.Black,
                        unselectedIconColor = androidx.compose.ui.graphics.Color.Gray,
                        unselectedTextColor = androidx.compose.ui.graphics.Color.Gray
                    )
                )
            }
        }
    ) { paddingValues ->
        androidx.compose.foundation.layout.Box(modifier = Modifier.padding(paddingValues)) {
            when (currentTab) {
                BottomTab.Home -> ArticlesScreen(viewModel)
                BottomTab.Favorites -> FavoritesScreen(viewModel)
            }
        }
    }
}
