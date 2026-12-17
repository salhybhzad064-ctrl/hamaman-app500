package com.hamaman.app.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.hamaman.app.ui.screens.*
import com.hamaman.app.viewmodel.IncidentViewModel

sealed class Screen(val route: String) {
    data object Dashboard : Screen("dashboard")
    data object IncidentForm : Screen("incident_form")
    data object IncidentList : Screen("incident_list")
    data object IncidentDetail : Screen("incident_detail/{incidentId}") {
        fun createRoute(id: Long) = "incident_detail/$id"
    }
}

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.Dashboard.route) {
        composable(Screen.Dashboard.route) {
            DashboardScreen(
                onAddIncident = { navController.navigate(Screen.IncidentForm.route) },
                onViewList = { navController.navigate(Screen.IncidentList.route) },
                onIncidentClick = { id -> navController.navigate(Screen.IncidentDetail.createRoute(id)) }
            )
        }
        composable(Screen.IncidentForm.route) {
            IncidentFormScreen(
                onBack = { navController.popBackStack() },
                onSaved = {
                    navController.popBackStack(Screen.IncidentList.route, false)
                    navController.navigate(Screen.IncidentList.route)
                }
            )
        }
        composable(Screen.IncidentList.route) {
            IncidentListScreen(
                onBack = { navController.popBackStack() },
                onIncidentClick = { id -> navController.navigate(Screen.IncidentDetail.createRoute(id)) }
            )
        }
        composable(
            Screen.IncidentDetail.route,
            arguments = listOf(navArgument("incidentId") { type = NavType.LongType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getLong("incidentId") ?: 0L
            IncidentDetailScreen(
                incidentId = id,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
