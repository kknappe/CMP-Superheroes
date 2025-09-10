package de.ams.app2.cmptest

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import de.ams.app2.cmptest.di.appModule
import de.ams.app2.cmptest.navigation.AppNavBar
import de.ams.app2.cmptest.navigation.AppNavHost
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.KoinApplication

@Composable
@Preview
fun App() {
    val navController = rememberNavController()

    KoinApplication(
        application = {
            modules(appModule())
        },
    ) {
        MaterialTheme {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            Scaffold(
                bottomBar = {
                    AppNavBar(
                        currentDestination = navBackStackEntry?.destination,
                        onRouteSelected = {
                            navController.navigate(it) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                    )
                },
            ) {
                AppNavHost(navController = navController)
            }
        }
    }
}
