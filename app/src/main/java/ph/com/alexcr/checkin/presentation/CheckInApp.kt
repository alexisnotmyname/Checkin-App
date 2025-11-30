package ph.com.alexcr.checkin.presentation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navOptions
import ph.com.alexcr.checkin.presentation.checkin.CheckInScreenRoot
import ph.com.alexcr.checkin.presentation.components.GradientBackground
import ph.com.alexcr.checkin.presentation.components.NavigationBottomBar
import ph.com.alexcr.checkin.presentation.history.CheckInHistoryRoot
import ph.com.alexcr.checkin.presentation.theme.LocalGradientColors

@Composable
fun CheckInApp() {
    val navController = rememberNavController()
    val snackBarHostState = remember { SnackbarHostState() }

    GradientBackground(
        gradientColors = LocalGradientColors.current
    ) {
        Scaffold(
            bottomBar = {
                NavigationBottomBar { topLevelDestination ->
                    val navOptions = navOptions {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }

                    when(topLevelDestination) {
                        TopLevelDestination.CHECK_IN -> navController.navigate(CheckInRoute.CheckIn, navOptions)
                        TopLevelDestination.HISTORY -> navController.navigate(CheckInRoute.History, navOptions)
                    }
                }
            },
            snackbarHost = {
                SnackbarHost(snackBarHostState)
            },
            containerColor = Color.Transparent,
            contentColor = MaterialTheme.colorScheme.onBackground,
        )
        { innerPadding ->

            NavHost(
                navController = navController,
                startDestination = CheckInRoute.CheckIn,
                modifier = Modifier.padding(innerPadding)
            ) {
                composable<CheckInRoute.CheckIn> {
                    CheckInScreenRoot()
                }

                composable<CheckInRoute.History> {
                    CheckInHistoryRoot()
                }
            }
        }
    }
}