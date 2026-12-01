package com.arsolver.app.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Apps
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.arsolver.app.dashboard.DashboardScreen
import com.arsolver.app.ui.PlaceholderScreen

private data class Destination(val route: String, val label: String, val icon: androidx.compose.ui.graphics.vector.ImageVector)

private val destinations = listOf(
    Destination("dashboard", "Home", Icons.Filled.Dashboard),
    Destination("instances", "Instances", Icons.Filled.Tune),
    Destination("applications", "Apps", Icons.AutoMirrored.Filled.Apps),
    Destination("settings", "Settings", Icons.Filled.Settings),
)

@Composable
fun ArSolverApp(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val backStack = navController.currentBackStackEntryAsState()
    val currentRoute = backStack.value?.destination?.route

    Scaffold(
        modifier = modifier,
        bottomBar = {
            NavigationBar {
                destinations.forEach { destination ->
                    NavigationBarItem(
                        selected = currentRoute == destination.route,
                        onClick = {
                            navController.navigate(destination.route) {
                                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(destination.icon, contentDescription = destination.label) },
                        label = { Text(destination.label) },
                    )
                }
            }
        },
    ) { innerPadding ->
        NavHost(navController = navController, startDestination = "dashboard", modifier = Modifier.then(Modifier)) {
            composable("dashboard") { DashboardScreen(innerPadding = innerPadding, onNavigate = navController::navigate) }
            composable("instances") { PlaceholderScreen("Instances", "Instance lifecycle and managed-profile support are planned for a later phase.", innerPadding) }
            composable("applications") { PlaceholderScreen("Applications", "Application discovery and installation are not available yet.", innerPadding) }
            composable("profiles") { PlaceholderScreen("Device profiles", "Profile editing is planned. Values will be descriptive metadata unless explicitly applied by supported Android APIs.", innerPadding) }
            composable("storage") { PlaceholderScreen("Storage", "Profile-aware import and backup are planned for a later phase.", innerPadding) }
            composable("diagnostics") { PlaceholderScreen("Diagnostics", "Google services and device compatibility checks are not implemented yet.", innerPadding) }
            composable("settings") { PlaceholderScreen("Settings", "Settings will be added as supported features are implemented.", innerPadding) }
        }
    }
}
