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

    NavHost(navController = navController, startDestination = "dashboard") {
        composable("dashboard") {
            DashboardScreen(
                viewModel = viewModel,
                onNavigateToForm = { navController.navigate("form") },
                onNavigateToList = { navController.navigate("list") },
                onNavigateToDetail = { id -> navController.navigate("detail/$id") }
            )
        }
        composable("list") {
            IncidentListScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToDetail = { id -> navController.navigate("detail/$id") },
                onNavigateToForm = { navController.navigate("form") }
            )
        }
        composable("form") {
            IncidentFormScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(
            route = "detail/{incidentId}",
            arguments = listOf(navArgument("incidentId") { type = NavType.LongType })
        ) { backStackEntry ->
            val incidentId = backStackEntry.arguments?.getLong("incidentId") ?: 0L
            IncidentDetailScreen(
                incidentId = incidentId,
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
