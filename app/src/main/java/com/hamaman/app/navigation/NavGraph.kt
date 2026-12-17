package com.hamaman.app.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.hamaman.app.ui.screens.DashboardScreen
import com.hamaman.app.ui.screens.IncidentDetailScreen
import com.hamaman.app.ui.screens.IncidentFormScreen
import com.hamaman.app.ui.screens.IncidentListScreen
import com.hamaman.app.viewmodel.IncidentViewModel

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    val viewModel: IncidentViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "dashboard"
    ) {
        composable("dashboard") {
            DashboardScreen(
                onAddIncident = { navController.navigate("form") },
                onViewList = { navController.navigate("list") },
                onIncidentClick = { id -> navController.navigate("detail/$id") },
                viewModel = viewModel
            )
        }

        composable("list") {
            IncidentListScreen(
                onBack = { navController.popBackStack() },
                onIncidentClick = { id -> navController.navigate("detail/$id") },
                viewModel = viewModel
            )
        }

        composable("form") {
            IncidentFormScreen(
                onBack = { navController.popBackStack() },
                onSaved = { navController.popBackStack() },
                viewModel = viewModel
            )
        }

        composable(
            route = "detail/{incidentId}",
            arguments = listOf(
                navArgument("incidentId") { type = NavType.LongType }
            )
        ) { backStackEntry ->
            val incidentId = backStackEntry.arguments?.getLong("incidentId") ?: 0L
            IncidentDetailScreen(
                incidentId = incidentId,
                onNavigateBack = { navController.popBackStack() },
                viewModel = viewModel
            )
        }
    }
}
