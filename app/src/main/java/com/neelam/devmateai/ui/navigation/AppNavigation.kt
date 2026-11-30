package com.neelam.devmateai.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.neelam.devmateai.ui.screens.getstarted.GetStartedRoute
import com.neelam.devmateai.ui.screens.home.HomeRoute
import com.neelam.devmateai.ui.screens.splash.SplashRoute

@Composable
fun AppNavigation(){
    val navController = rememberNavController()
    NavHost(navController= navController , startDestination = "splash"){
        composable("splash") {
            SplashRoute(onSplashFinished ={
                navController.navigate("get_started") {
                    popUpTo("splash") {
                        inclusive = true

            }}}
            )
        }
        composable("get_started") {
            GetStartedRoute(onGetStartedClick = {
                navController.navigate("home") {
                    popUpTo("get_started") {
                        inclusive = true

                    }}
            })
        }
        composable("home"){
            HomeRoute()
        }
    }
}