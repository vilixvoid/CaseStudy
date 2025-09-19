package com.mayhestagilangm.testkerja.casestudy.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.mayhestagilangm.testkerja.casestudy.ui.screen.UserDetailScreen
import com.mayhestagilangm.testkerja.casestudy.ui.screen.UserListScreen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "users") {
        composable("users") {
            UserListScreen(onUserClick = { userId ->
                navController.navigate("userDetail/$userId")
            })
        }
        composable(
            "userDetail/{userId}",
            arguments = listOf(navArgument("userId") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("userId") ?: 0
            UserDetailScreen(userId = id, onBack = { navController.popBackStack() })
        }
    }
}
