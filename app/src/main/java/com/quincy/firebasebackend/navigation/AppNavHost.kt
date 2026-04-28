package com.quincy.firebasebackend.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.quincy.firebasebackend.ui.theme.screens.getstarted.GetStartedScreen
import com.quincy.firebasebackend.ui.theme.screens.home.HomeScreen
import com.quincy.firebasebackend.ui.theme.screens.login.Loginscreen
import com.quincy.firebasebackend.ui.theme.screens.products.AddProductsScreen
import com.quincy.firebasebackend.ui.theme.screens.products.UpdateProductsScreen
import com.quincy.firebasebackend.ui.theme.screens.products.ViewProductsScreen
import com.quincy.firebasebackend.ui.theme.screens.registration.RegistrationScreen
import com.quincy.firebasebackend.ui.theme.screens.splash.SplashScreen

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUTE_SPLASH
) {
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = startDestination
    ) {
        composable(ROUTE_SPLASH) {
            SplashScreen(navController = navController)
        }
        composable(ROUTE_LOGIN) {
            Loginscreen(navController = navController)
        }
        composable(ROUTE_REGISTER) {
            RegistrationScreen(navController = navController)
        }
        composable(ROUTE_GET_STARTED) {
            GetStartedScreen(navController = navController)
        }
        composable(ROUTE_HOME) {
            HomeScreen(navController = navController)
        }
        composable(ROUTE_ADD_PRODUCTS) {
            AddProductsScreen(navController = navController)
        }
        composable(ROUTE_VIEW_PRODUCTS) {
            ViewProductsScreen(navController = navController)
        }
        composable(
            route = "$ROUTE_UPDATE_PRODUCTS/{id}",
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")
            UpdateProductsScreen(navController = navController, id = id ?: "")
        }
    }
}
