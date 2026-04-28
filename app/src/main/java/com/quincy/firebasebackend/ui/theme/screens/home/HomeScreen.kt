package com.quincy.firebasebackend.ui.theme.screens.home

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.quincy.firebasebackend.navigation.AppNavHost
import com.quincy.firebasebackend.navigation.ROUTE_ADD_PRODUCTS
import com.quincy.firebasebackend.navigation.ROUTE_VIEW_PRODUCTS

@Composable
fun HomeScreen(navController: NavHostController) {
    val bottomNavController = rememberNavController()
    val navBackStackEntry by bottomNavController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val items = listOf(
        BottomNavItem("Add Product", ROUTE_ADD_PRODUCTS, Icons.Default.Add),
        BottomNavItem("View Products", ROUTE_VIEW_PRODUCTS, Icons.Default.List)
    )

    // Only show bottom bar on product screens
    val showBottomBar = currentDestination?.route in listOf(ROUTE_ADD_PRODUCTS, ROUTE_VIEW_PRODUCTS)

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    items.forEach { item ->
                        NavigationBarItem(
                            icon = { Icon(item.icon, contentDescription = item.title) },
                            label = { Text(item.title) },
                            selected = currentDestination?.hierarchy?.any { it.route == item.route } == true,
                            onClick = {
                                bottomNavController.navigate(item.route) {
                                    popUpTo(bottomNavController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        AppNavHost(navController = bottomNavController, modifier = Modifier.padding(innerPadding))
    }
}

data class BottomNavItem(
    val title: String,
    val route: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

@Preview
@Composable
private fun Homeprev() {
    HomeScreen(rememberNavController())
}
