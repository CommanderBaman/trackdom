package com.nexus.trackdom

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.nexus.trackdom.ui.navigation.Route
import com.nexus.trackdom.ui.screen.HomeScreen
import com.nexus.trackdom.ui.screen.SettingsScreen
import com.nexus.trackdom.ui.theme.TrackDomTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TrackDomTheme {

                val navController = rememberNavController()
                NavHost(
                    navController = navController, startDestination = Route.HomeScreen
                ) {
                    composable<Route.HomeScreen> {
                        HomeScreen(onNavigateToSettings = {
                            navController.navigate(
                                Route.SettingsScreen
                            )
                        })
                    }
                    composable<Route.SettingsScreen> {
                        SettingsScreen()
                    }
                }
            }
        }
    }
}

