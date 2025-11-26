package com.rijadh.moviebrowser.ui.theme.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.rijadh.moviebrowser.ui.theme.ThemeMode
import com.rijadh.moviebrowser.ui.theme.components.BottomNavBar
import com.rijadh.moviebrowser.ui.theme.components.ThemeDialog
import com.rijadh.moviebrowser.ui.theme.components.TopAppBar
import com.rijadh.moviebrowser.ui.theme.screens.*
import com.rijadh.moviebrowser.ui.theme.viewmodel.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavGraph(
    themeMode: ThemeMode,
    onThemeChange: (ThemeMode) -> Unit
) {
    val navController = rememberNavController()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val showBars = currentRoute != null && !currentRoute.startsWith(Routes.DETAILS)

    var showThemeDialog by remember { mutableStateOf(false) }
    var showConfirmFavoritesDialog by remember { mutableStateOf(false) }
    var currentFavoritesVM: FavoritesViewModel? by remember { mutableStateOf(null) }

    Scaffold(

        topBar = {
            when (currentRoute) {

                Routes.HOME -> {
                    TopAppBar(
                        title = "Popular Movies",
                        showMenu = true,
                        menuItems = { dismiss ->
                            DropdownMenuItem(
                                text = { Text("Theme") },
                                onClick = {
                                    dismiss()
                                    showThemeDialog = true
                                }
                            )
                        }
                    )
                }

                Routes.FAVORITES -> {
                    TopAppBar(
                        title = "Favorites",
                        showBackButton = true,
                        onBackClick = { navController.popBackStack() },
                        showMenu = true,
                        menuItems = { dismiss ->
                            DropdownMenuItem(
                                text = { Text("Clear All Favorites") },
                                onClick = {
                                    dismiss()
                                    showConfirmFavoritesDialog = true
                                }
                            )
                        }
                    )
                }

                Routes.SEARCH -> {
                    TopAppBar(
                        title = "Search",
                        showBackButton = true,
                        onBackClick = { navController.popBackStack() }
                    )
                }

                else -> {}
            }
        },

        bottomBar = {
            if (showBars) BottomNavBar(navController)
        }

    ) { padding ->

        /** THEME DIALOG */
        if (showThemeDialog) {
            ThemeDialog(
                currentMode = themeMode,
                onThemeSelected = {
                    onThemeChange(it)
                    showThemeDialog = false
                },
                onDismiss = { showThemeDialog = false }
            )
        }

        /** CONFIRM CLEAR FAVORITES DIALOG */
        if (showConfirmFavoritesDialog) {
            AlertDialog(
                onDismissRequest = { showConfirmFavoritesDialog = false },
                title = { Text("Clear All Favorites") },
                text = { Text("Are you sure you want to remove all favorite movies?") },
                confirmButton = {
                    TextButton(onClick = {
                        currentFavoritesVM?.clearFavorites()
                        showConfirmFavoritesDialog = false
                    }) {
                        Text("Yes", color = MaterialTheme.colorScheme.error)
                    }
                },
                dismissButton = {
                    TextButton(onClick = {
                        showConfirmFavoritesDialog = false
                    }) { Text("No") }
                }
            )
        }

        /** NAVIGATION HOST */
        NavHost(
            navController = navController,
            startDestination = Routes.HOME,
            modifier = Modifier.padding(padding)
        ) {

            composable(Routes.HOME) {
                val vm: HomeViewModel = hiltViewModel()
                HomeScreen(
                    viewModel = vm,
                    onMovieClick = { id ->
                        navController.navigate("${Routes.DETAILS}/$id")
                    }
                )
            }

            composable(Routes.SEARCH) {
                val vm: SearchViewModel = hiltViewModel()
                SearchScreen(
                    viewModel = vm,
                    onMovieClick = { id ->
                        navController.navigate("${Routes.DETAILS}/$id")
                    }
                )
            }

            composable(Routes.FAVORITES) {
                val vm: FavoritesViewModel = hiltViewModel()
                LaunchedEffect(Unit) { vm.loadFavorites() }
                currentFavoritesVM = vm

                FavoritesScreen(
                    viewModel = vm,
                    onMovieClick = { id ->
                        navController.navigate("${Routes.DETAILS}/$id")
                    }
                )
            }

            composable(
                "${Routes.DETAILS}/{movieId}",
                arguments = listOf(navArgument("movieId") { type = NavType.IntType })
            ) { entry ->
                val movieId = entry.arguments!!.getInt("movieId")
                val vm: DetailsViewModel = hiltViewModel()

                LaunchedEffect(movieId) {
                    vm.loadMovie(movieId)
                }

                DetailsScreen(viewModel = vm)
            }
        }
    }
}
