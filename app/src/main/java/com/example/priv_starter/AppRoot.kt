package com.example.priv_starter

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.priv_starter.core.Route
import com.example.priv_starter.feature.detail.DetailScreen
import com.example.priv_starter.feature.home.HomeScreen
import com.example.priv_starter.feature.settings.ProfileScreen

private data class Tab(val route: Route, @StringRes val label: Int, val icon: ImageVector)

private val tabs = listOf(
    Tab(Route.Home, R.string.nav_home, Icons.Default.Home),
    Tab(Route.Profile, R.string.nav_profile, Icons.Default.Settings),
)

@Composable
fun AppRoot() {
    val nav = rememberNavController()
    val current = nav.currentBackStackEntryAsState().value?.destination?.route

    Scaffold(
        contentWindowInsets = WindowInsets(0),
        bottomBar = {
            if (tabs.any { it.route.path == current }) {
                NavigationBar {
                    tabs.forEach { tab ->
                        NavigationBarItem(
                            selected = current == tab.route.path,
                            onClick = {
                                nav.navigate(tab.route.path) {
                                    popUpTo(nav.graph.findStartDestination().id){ saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(tab.icon, contentDescription = null) },
                            label = { Text(stringResource(tab.label)) },
                        )
                    }
                }
            }
        },
    ) { pad ->
        NavHost(
            navController = nav,
            startDestination = Route.Home.path,
            modifier = Modifier.padding(pad).consumeWindowInsets(pad),
        ) {
            composable(Route.Home.path) {
                HomeScreen(onOpen = { nav.navigate(Route.Detail.create(it)) })
            }
            composable(Route.Profile.path) { ProfileScreen() }
            composable(
                Route.Detail.path,
                arguments = listOf(navArgument(Route.Detail.ARG_ID) { type = NavType.IntType }),
            ) { DetailScreen(onBack = { nav.popBackStack() }) }
        }
    }
}