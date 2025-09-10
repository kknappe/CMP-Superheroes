package de.ams.app2.cmptest.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Details
import androidx.compose.material.icons.filled.Home
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import de.ams.app2.cmptest.screen.details.DetailsScreen
import de.ams.app2.cmptest.screen.start.StartScreen
import kotlinx.serialization.Serializable

@Serializable
object Start

@Serializable
object Detail

class TopLevelNavDestination<T>(
    val label: String,
    val route: T,
    val icon: ImageVector,
    val description: String,
    val composable: @Composable () -> Unit,
)

val topLevelNavDestinations =
    listOf(
        TopLevelNavDestination(
            label = "Start",
            route = Start,
            icon = Icons.Default.Home,
            description = "Start-Description",
            composable = {
                StartScreen()
            },
        ),
        TopLevelNavDestination(
            label = "Details",
            route = Detail,
            icon = Icons.Default.Details,
            description = "Details-Description",
            composable = {
                DetailsScreen()
            },
        ),
    )

@Composable
fun AppNavHost(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Start) {
        topLevelNavDestinations.forEach { destination ->
            composable(destination.route::class) {
                destination.composable()
            }
        }
    }
}
