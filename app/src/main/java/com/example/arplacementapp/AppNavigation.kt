package com.example.arplacementapp

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

// App ke navigation routes
sealed class Screen(val route: String) {
    object DrillList : Screen("drill_list")
    object DrillDetail : Screen("drill_detail/{drillId}") {
        fun createRoute(drillId: String) = "drill_detail/$drillId"
    }
    object ArView : Screen("ar_view/{drillId}") {
        fun createRoute(drillId: String) = "ar_view/$drillId"
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val drills = getDummyDrills()

    NavHost(navController = navController, startDestination = Screen.DrillList.route) {
        // Drill list screen
        composable(Screen.DrillList.route) {
            DrillListScreen(navController = navController, drills = drills)
        }
        // Drill detail screen
        composable(Screen.DrillDetail.route) { backStackEntry ->
            val drillId = backStackEntry.arguments?.getString("drillId")
            val drill = drills.find { it.id == drillId }
            drill?.let {
                DrillDetailScreen(navController = navController, drill = it)
            }
        }
        // AR screen
        composable(Screen.ArView.route) { backStackEntry ->
            val drillId = backStackEntry.arguments?.getString("drillId")
            val drill = drills.find { it.id == drillId }
            drill?.let {
                ArScreen(drill = it)
            }
        }
    }
}
