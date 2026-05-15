package com.example.janaushadhifinder.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.janaushadhifinder.viewmodel.HomeViewModel
import com.example.janaushadhifinder.viewmodel.SearchViewModel
import com.example.janaushadhifinder.viewmodel.StoreViewModel

sealed class Screen(val route: String) {
    object Home         : Screen("home")
    object Search       : Screen("search")
    object StoreLocator : Screen("stores")
    object Savings      : Screen("savings")
    object Detail       : Screen("detail/{medicineId}") {
        fun createRoute(id: String) = "detail/$id"
    }
}

data class BottomNavItem(
    val screen: Screen, val label: String,
    val selectedIcon: ImageVector, val unselectedIcon: ImageVector
)

val bottomNavItems = listOf(
    BottomNavItem(Screen.Home,         "Home",    Icons.Filled.Home,    Icons.Outlined.Home),
    BottomNavItem(Screen.Search,       "Search",  Icons.Filled.Search,  Icons.Outlined.Search),
    BottomNavItem(Screen.StoreLocator, "Stores",  Icons.Filled.Store,   Icons.Outlined.Store),
    BottomNavItem(Screen.Savings,      "Savings", Icons.Filled.Savings, Icons.Outlined.Savings),
)

@Composable
fun JanAushadhiApp() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val showBottomBar = currentRoute?.startsWith("detail/") == false

    // ✅ ViewModels created ONCE at app level — never destroyed on tab switch
    val homeViewModel: HomeViewModel     = viewModel()
    val searchViewModel: SearchViewModel = viewModel()
    val storeViewModel: StoreViewModel   = viewModel()

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(containerColor = Color.White) {
                    bottomNavItems.forEach { item ->
                        val isSelected = navBackStackEntry?.destination
                            ?.hierarchy?.any { it.route == item.screen.route } == true
                        NavigationBarItem(
                            icon = {
                                Icon(if (isSelected) item.selectedIcon else item.unselectedIcon,
                                    item.label)
                            },
                            label = {
                                Text(item.label, fontSize = 10.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal)
                            },
                            selected = isSelected,
                            onClick = {
                                navController.navigate(item.screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState    = true
                                }
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor   = Color(0xFF1565C0),
                                selectedTextColor   = Color(0xFF1565C0),
                                indicatorColor      = Color(0xFFE8F0FE),
                                unselectedIconColor = Color(0xFF616161),
                                unselectedTextColor = Color(0xFF616161)
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(navController, startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding)) {

            composable(Screen.Home.route) {
                HomeScreen(
                    onSearchClick     = { navController.navigate(Screen.Search.route) },
                    onMedicineClick   = { id -> navController.navigate(Screen.Detail.createRoute(id)) },
                    onFindStoresClick = { navController.navigate(Screen.StoreLocator.route) },
                    viewModel         = homeViewModel
                )
            }
            composable(Screen.Search.route) {
                SearchScreen(
                    onMedicineClick = { id -> navController.navigate(Screen.Detail.createRoute(id)) },
                    viewModel       = searchViewModel
                )
            }
            composable(Screen.Detail.route,
                arguments = listOf(navArgument("medicineId") { type = NavType.StringType })) {
                val medicineId = it.arguments?.getString("medicineId") ?: return@composable
                MedicineDetailScreen(
                    medicineId   = medicineId,
                    onBack       = { navController.popBackStack() },
                    onFindStores = { navController.navigate(Screen.StoreLocator.route) { popUpTo(Screen.Home.route) } }
                )
            }
            composable(Screen.StoreLocator.route) {
                StoreLocatorScreen(viewModel = storeViewModel)
            }
            composable(Screen.Savings.route) {
                SavingsScreen(onMedicineClick = { id -> navController.navigate(Screen.Detail.createRoute(id)) })
            }
        }
    }
}