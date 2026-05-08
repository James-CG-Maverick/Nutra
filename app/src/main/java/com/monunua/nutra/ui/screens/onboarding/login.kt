package com.monunua.nutra.ui.screens.login

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.monunua.nutra.R

@Composable
fun LoginScreen(navController: NavController) {

    // INPUT FIELDS
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        // BACKGROUND IMAGE
        Image(
            painter = painterResource(id = R.drawable.login),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // GREEN OVERLAY
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color(0xFF2E5E4E).copy(alpha = 0.25f)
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
            Spacer(modifier = Modifier.height(28.dp))

            // EMAIL FIELD
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },

                label = {
                    Text(
                        "Email",
                        color = Color(0xFFE8F5E9)
                    )
                },

                singleLine = true,

                colors = OutlinedTextFieldDefaults.colors(

                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,

                    focusedBorderColor = Color(0xFFB7D6C0),
                    unfocusedBorderColor = Color(0xFF8FA89A),

                    cursorColor = Color.White,

                    focusedContainerColor = Color(0xCC1E3A2F),
                    unfocusedContainerColor = Color(0xB31E3A2F)
                ),

                shape = RoundedCornerShape(20.dp),

                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // PASSWORD FIELD
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },

                label = {
                    Text(
                        "Password",
                        color = Color(0xFFE8F5E9)
                    )
                },

                visualTransformation = PasswordVisualTransformation(),

                singleLine = true,

                colors = OutlinedTextFieldDefaults.colors(

                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,

                    focusedBorderColor = Color(0xFFB7D6C0),
                    unfocusedBorderColor = Color(0xFF8FA89A),

                    cursorColor = Color.White,

                    focusedContainerColor = Color(0xCC1E3A2F),
                    unfocusedContainerColor = Color(0xB31E3A2F)
                ),

                shape = RoundedCornerShape(20.dp),

                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            // LOGIN BUTTON
            Button(

                onClick = {

                    when {

                        email.isBlank() -> {
                            println("Email is required")
                        }

                        password.isBlank() -> {
                            println("Password is required")
                        }

                        else -> {
                            println("Logging in...")
                            navController.navigate("home")
                        }
                    }

                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),

                shape = RoundedCornerShape(20.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF2E5E4E)
                )

            ) {

                Text(
                    text = "Login",
                    color = Color.White,
                    fontSize = 16.sp
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                navController.navigate("onboardingscreen")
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
                // SIGN UP TEXT
                Text(
                    text = "Don't have an account? Sign Up",
                    color = Color.Black.copy(alpha = 0.9f),
                    fontSize = 14.sp,
                    modifier = Modifier.align(Alignment.CenterVertically)
                )
            }

            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {

    LoginScreen(rememberNavController())

}