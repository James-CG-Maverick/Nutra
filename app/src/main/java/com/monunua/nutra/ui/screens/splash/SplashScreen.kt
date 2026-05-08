package com.monunua.nutra.ui.screens.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.monunua.nutra.R
import kotlinx.coroutines.delay
@Composable
fun SplashScreen(navController: NavController) {

    // Runs once when screen opens
    LaunchedEffect(Unit) {

        // Splash duration
        delay(2500)

        // Navigate away
        navController.navigate("home") {

            // Removes splash from backstack
            popUpTo("splashscreen") {
                inclusive = true
            }
        }
    }

    // UI
    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        Image(
            painter = painterResource(id = R.drawable.img),
            contentDescription = "",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

    }
}


@Preview(showBackground = true)
@Composable

fun SplashScreenPreview(){

    SplashScreen(rememberNavController())

}

