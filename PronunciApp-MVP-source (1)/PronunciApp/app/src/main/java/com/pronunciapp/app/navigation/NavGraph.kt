package com.pronunciapp.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.NavType
import com.pronunciapp.app.ui.screens.FavoritesScreen
import com.pronunciapp.app.ui.screens.HomeScreen
import com.pronunciapp.app.ui.screens.ProgressScreen
import com.pronunciapp.app.ui.screens.SearchScreen
import com.pronunciapp.app.ui.screens.WordDetailScreen

object Routes {
    const val HOME = "home"
    const val SEARCH = "search"
    const val FAVORITES = "favorites"
    const val PROGRESS = "progress"
    const val WORD_DETAIL = "word/{word}"
    fun wordDetail(word: String) = "word/$word"
}

@Composable
fun AppNavGraph() {
    val navController: NavHostController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.HOME) {

        composable(Routes.HOME) {
            HomeScreen(
                onNavigateSearch = { navController.navigate(Routes.SEARCH) },
                onNavigateFavorites = { navController.navigate(Routes.FAVORITES) },
                onNavigateProgress = { navController.navigate(Routes.PROGRESS) }
            )
        }

        composable(Routes.SEARCH) {
            SearchScreen(
                onBack = { navController.popBackStack() },
                onWordFound = { word -> navController.navigate(Routes.wordDetail(word)) }
            )
        }

        composable(
            route = Routes.WORD_DETAIL,
            arguments = listOf(navArgument("word") { type = NavType.StringType })
        ) { backStackEntry ->
            val word = backStackEntry.arguments?.getString("word").orEmpty()
            WordDetailScreen(
                word = word,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.FAVORITES) {
            FavoritesScreen(
                onBack = { navController.popBackStack() },
                onOpenWord = { word -> navController.navigate(Routes.wordDetail(word)) }
            )
        }

        composable(Routes.PROGRESS) {
            ProgressScreen(onBack = { navController.popBackStack() })
        }
    }
}
