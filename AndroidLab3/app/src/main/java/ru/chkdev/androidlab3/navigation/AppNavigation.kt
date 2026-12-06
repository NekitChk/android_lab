package com.example.techstore.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.techstore.ui.screens.FavoritesScreen
import com.example.techstore.ui.screens.HomeScreen
import com.example.techstore.ui.screens.product.ProductRoute

@Composable
fun AppNavigation(
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Home,
        modifier = modifier
    ) {
        composable<Home> {
            HomeScreen(
                onOpenProduct = { productId ->
                    navController.navigate(
                        ProductDetails(productId = productId)
                    )
                },
                onOpenFavorites = {
                    navController.navigate(Favorites)
                }
            )
        }

        composable<ProductDetails> {
            ProductRoute(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable<Favorites> {
            FavoritesScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
