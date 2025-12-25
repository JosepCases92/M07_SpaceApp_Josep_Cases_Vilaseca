package com.example.spaceappsjosepcases.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.spaceappsjosepcases.ui.login.LoginScreen
import com.example.spaceappsjosepcases.ui.splash.SplashScreen
import com.example.spaceappsjosepcases.ui.rockets.RocketListScreen
import com.example.spaceappsjosepcases.ui.rockets.RocketDetailScreen

object Routes {
    const val SPLASH = "splash"
    const val LOGIN = "login"
    const val ROCKET_LIST = "rockets"
    const val ROCKET_DETAIL = "rocket_detail"
}

@Composable
fun AppNavGraph(
    startDestination: String = Routes.SPLASH   // 👈 CLAVE
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = startDestination      // 👈 CLAVE
    ) {

        composable(Routes.SPLASH) {
            SplashScreen(navController)
        }

        composable(Routes.LOGIN) {
            LoginScreen(navController)
        }

        composable(Routes.ROCKET_LIST) {
            RocketListScreen(navController)
        }

        composable("${Routes.ROCKET_DETAIL}/{rocketId}") { backStackEntry ->
            val rocketId = backStackEntry.arguments?.getString("rocketId")
            rocketId?.let {
                RocketDetailScreen(navController, it)
            }
        }
    }
}
