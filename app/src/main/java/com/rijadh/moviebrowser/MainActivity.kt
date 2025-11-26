package com.rijadh.moviebrowser

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.rijadh.moviebrowser.ui.theme.MovieBrowserTheme
import com.rijadh.moviebrowser.ui.theme.navigation.AppNavGraph
import com.rijadh.moviebrowser.ui.theme.viewmodel.ThemeViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val themeViewModel: ThemeViewModel = hiltViewModel()
            val themeMode by themeViewModel.themeMode.collectAsState()

            MovieBrowserTheme(themeMode = themeMode) {
                AppNavGraph(
                    themeMode = themeMode,
                    onThemeChange = { themeViewModel.setTheme(it) }
                )
            }
        }
    }
}
