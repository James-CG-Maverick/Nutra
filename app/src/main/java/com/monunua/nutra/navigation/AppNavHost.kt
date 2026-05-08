package com.monunua.nutra.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.monunua.nutra.model.getRecipeById
import com.monunua.nutra.navigation.ROUT_HOME
import com.monunua.nutra.ui.screens.home.HomeScreen
import com.monunua.nutra.ui.screens.home.RecipeDetailScreen
import com.monunua.nutra.ui.screens.login.LoginScreen
import com.monunua.nutra.ui.screens.onboarding.OnboardingScreen
import com.monunua.nutra.ui.screens.onboarding.OnboardingScreenPreview
import com.monunua.nutra.ui.screens.profile.ProfileScreen
import com.monunua.nutra.ui.screens.splash.SplashScreen

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUT_SPLASH
) {

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {

        composable(ROUT_HOME) {
            HomeScreen(navController)
        }

        composable(
            route = Screen.RecipeDetail.route,
            arguments = listOf(navArgument("recipeId") { type = NavType.IntType })
        ) { backStackEntry ->

            val id = backStackEntry.arguments?.getInt("recipeId") ?: 0
            val recipe = getRecipeById(id)

            RecipeDetailScreen(navController, recipe = recipe)
        }

        composable(ROUT_ONBOARDING) {
            OnboardingScreen(navController)
        }

        composable(ROUT_LOGIN) {
            LoginScreen(navController)
        }


        composable(ROUT_SPLASH) {
            SplashScreen(navController)
        }


        composable(ROUT_PROFILE) {
            ProfileScreen(navController)
        }



    }
}