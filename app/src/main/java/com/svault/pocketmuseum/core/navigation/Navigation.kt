package com.svault.pocketmuseum.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.svault.pocketmuseum.add.AddScreen
import com.svault.pocketmuseum.detail.DetailScreen
import com.svault.pocketmuseum.home.HomeScreen

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object Add : Screen("add")
    data object Detail : Screen("detail/{itemId}/{itemName}/{itemCategory}") {
        fun createRoute(itemId: Int, itemName: String, itemCategory: String): String {
            return "detail/$itemId/$itemName/$itemCategory"
        }
    }
}

@Composable
fun PocketMuseumNavigation(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(navController = navController)
        }

        composable(Screen.Add.route) {
            AddScreen(navController = navController)
        }

        composable(
            route = Screen.Detail.route,
            arguments = listOf(
                navArgument("itemId") { type = NavType.IntType },
                navArgument("itemName") { type = NavType.StringType },
                navArgument("itemCategory") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val itemId = backStackEntry.arguments?.getInt("itemId") ?: 0
            val itemName = backStackEntry.arguments?.getString("itemName") ?: ""
            val itemCategory = backStackEntry.arguments?.getString("itemCategory") ?: ""

            DetailScreen(
                navController = navController,
                itemId = itemId,
                itemName = itemName,
                itemCategory = itemCategory
            )
        }
    }
}
