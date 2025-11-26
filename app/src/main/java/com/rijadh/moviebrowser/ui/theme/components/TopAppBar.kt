package com.rijadh.moviebrowser.ui.theme.components

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.AccountCircle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBar(
    title: String,
    showBackButton: Boolean = false,
    showMenu: Boolean = false,
    showSearch: Boolean = false,
    showAccount: Boolean = false,
    onBackClick: () -> Unit = {},

    // Menu items come from AppNavGraph
    menuItems: (@Composable (onDismiss: () -> Unit) -> Unit)? = null,

    onSearchClick: () -> Unit = {},
    onAccountClick: () -> Unit = {}
) {

    var menuExpanded by remember { mutableStateOf(false) }

    TopAppBar(
        title = { Text(title, style = MaterialTheme.typography.titleLarge) },

        navigationIcon = {
            if (showBackButton) {
                IconButton(onClick = onBackClick) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                }
            }
        },

        actions = {

            if (showSearch) {
                IconButton(onClick = onSearchClick) {
                    Icon(Icons.Default.Search, contentDescription = "Search")
                }
            }

            if (showAccount) {
                IconButton(onClick = onAccountClick) {
                    Icon(Icons.Default.AccountCircle, contentDescription = "Account")
                }
            }

            if (showMenu && menuItems != null) {
                IconButton(onClick = { menuExpanded = true }) {
                    Icon(Icons.Default.MoreVert, contentDescription = "Menu")
                }

                DropdownMenu(
                    expanded = menuExpanded,
                    onDismissRequest = { menuExpanded = false }
                ) {
                    menuItems { menuExpanded = false }
                }
            }
        }
    )
}
