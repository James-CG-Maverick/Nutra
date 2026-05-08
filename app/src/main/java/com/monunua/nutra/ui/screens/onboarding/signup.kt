package com.monunua.nutra.ui.screens.onboarding

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.monunua.nutra.R

@Composable
fun OnboardingScreen(navController: NavController) {

    // INPUT FIELDS
    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize()) {

        // BACKGROUND IMAGE
        Image(
            painter = painterResource(id = R.drawable.signup2),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // SOFT GRADIENT OVERLAY
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color(0xFF2E5E4E).copy(alpha = 0.75f)
                        )
                    )
                    )
                )

        // CONTENT
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 40.dp),
            verticalArrangement = Arrangement.Bottom
        ) {
            // USERNAME
            OutlinedTextField(
                value = username,
                onValueChange = { username = it },
                label = {
                    Text("Username", color = Color.White)
                },
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    // TEXT COLORS
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    // BORDER COLORS
                    focusedBorderColor = Color(0xFFB7D6C0),
                    unfocusedBorderColor = Color(0xFF8FA89A),
                    // CURSOR
                    cursorColor = Color.White,
                    // CONTAINER
                    focusedContainerColor = Color(0xCC1E3A2F),
                    unfocusedContainerColor = Color(0xB31E3A2F)
                ),

                shape = RoundedCornerShape(20.dp),

                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(14.dp))

            // EMAIL
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = {
                    Text("Email", color = Color.White)
                },
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    // TEXT COLORS
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    // BORDER COLORS
                    focusedBorderColor = Color(0xFFB7D6C0),
                    unfocusedBorderColor = Color(0xFF8FA89A),
                    // CURSOR
                    cursorColor = Color.White,
                    // CONTAINER
                    focusedContainerColor = Color(0xCC1E3A2F),
                    unfocusedContainerColor = Color(0xB31E3A2F)
                ),

                shape = RoundedCornerShape(20.dp),

                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(14.dp))

            // PASSWORD
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = {
                    Text("Password", color = Color.White)
                },
                visualTransformation = PasswordVisualTransformation(),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    // TEXT COLORS
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    // BORDER COLORS
                    focusedBorderColor = Color(0xFFB7D6C0),
                    unfocusedBorderColor = Color(0xFF8FA89A),
                    // CURSOR
                    cursorColor = Color.White,
                    // CONTAINER
                    focusedContainerColor = Color(0xCC1E3A2F),
                    unfocusedContainerColor = Color(0xB31E3A2F)
                ),

                shape = RoundedCornerShape(20.dp),

                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(14.dp))

            // CONFIRM PASSWORD
            OutlinedTextField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it },
                label = {
                    Text("Confirm Password", color = Color.White)
                },
                visualTransformation = PasswordVisualTransformation(),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    // TEXT COLORS
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    // BORDER COLORS
                    focusedBorderColor = Color(0xFFB7D6C0),
                    unfocusedBorderColor = Color(0xFF8FA89A),
                    // CURSOR
                    cursorColor = Color.White,
                    // CONTAINER
                    focusedContainerColor = Color(0xCC1E3A2F),
                    unfocusedContainerColor = Color(0xB31E3A2F)
                ),

                shape = RoundedCornerShape(20.dp),

                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(70.dp))

            Button(
                onClick = {
                    navController.navigate("loginscreen")
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(35.dp),

                shape = RoundedCornerShape(20.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent
                ),

                border = BorderStroke(
                    width = 1.dp,
                    color = Color.White.copy(alpha = 0.8f)
                )

            ) {

                Text(
                    text = "Already have an account?......log in",
                    color = Color.White.copy(alpha = 0.9f),
                    fontSize = 14.sp
                )
            }

            Spacer(modifier = Modifier.height(5.dp))

            Button(

                onClick = {

                    when {

                        username.isBlank() -> {
                            println("Please create a Usename")
                        }

                        email.isBlank() -> {
                            println("An Email is required")
                        }

                        password.isBlank() -> {
                            println("A Password is required")
                        }

                        password != confirmPassword -> {
                            println("The Passwords do not match")
                        }

                        else -> {
                            navController.navigate("home")
                        }
                    }

                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF2E5E4E)
                ),

                shape = RoundedCornerShape(20.dp)

            ) {

                Text(
                    text = "Create Account",
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun OnboardingScreenPreview() {

    OnboardingScreen(rememberNavController())

}