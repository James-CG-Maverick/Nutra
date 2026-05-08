package com.monunua.nutra.navigation

const val ROUT_HOME = "home"

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object RecipeDetail : Screen("recipe_detail/{recipeId}") {
        fun createRoute(id: Int) = "recipe_detail/$id"
    }
}

const val ROUT_ONBOARDING = "onboardingscreen"

const val ROUT_LOGIN= "loginscreen"

const val ROUT_SPLASH= "splashscreen"

const val ROUT_PROFILE= "profile"