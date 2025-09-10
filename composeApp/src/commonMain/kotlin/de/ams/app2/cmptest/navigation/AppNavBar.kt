package de.ams.app2.cmptest.navigation

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy

@Composable
fun AppNavBar(
    currentDestination: NavDestination?,
    onRouteSelected: (Any) -> Unit,
) {
    NavigationBar {
        topLevelNavDestinations.forEach { topLevelRoute ->
            NavigationBarItem(
                selected = currentDestination?.hierarchy?.any { it.hasRoute(topLevelRoute.route::class) } == true,
                onClick = { onRouteSelected(topLevelRoute.route) },
                icon = {
                    Icon(
                        topLevelRoute.icon,
                        contentDescription = topLevelRoute.description,
                    )
                },
                label = { Text(topLevelRoute.label) },
            )
        }
    }
}
