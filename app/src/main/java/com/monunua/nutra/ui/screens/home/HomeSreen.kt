package com.monunua.nutra.ui.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.monunua.nutra.R.drawable.img
import androidx.compose.material3.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.filled.Tune
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.filled.Person
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

///
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune

import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults

import androidx.compose.runtime.*
import com.monunua.nutra.model.recipes

///

@Composable
fun HomeScreen( navController: NavController) {

    var searchText by remember {
        mutableStateOf("")
    }

    Scaffold(

        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {

                Text(
                    text = "Good morning, James 👋",
                    fontSize = 15.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = "Let’s fuel your best self",
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 50.sp
                )

                Spacer(modifier = Modifier.height(3.dp))

                // SEARCH BAR
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(
                            elevation = 10.dp,
                            shape = RoundedCornerShape(30.dp)
                        )
                        .clip(RoundedCornerShape(30.dp))
                        .background(Color.White)
                        .padding(horizontal = 6.dp, vertical = 4.dp)
                ) {

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        // SEARCH ICON
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = null,
                            tint = Color.Gray
                        )

                        Spacer(modifier = Modifier.width(10.dp))

                        // PLACEHOLDER TEXT
                        TextField(
                            value = searchText,

                            onValueChange = {
                                searchText = it
                            },

                            placeholder = {
                                Text("Search for recipes...")
                            },

                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent,
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent
                            ),

                            modifier = Modifier.weight(1f)
                        )

                        Spacer(modifier = Modifier.weight(1f))

                        // GREEN FILTER BUTTON
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF5D9C59)),
                            contentAlignment = Alignment.Center
                        ) {

                            Icon(
                                imageVector = Icons.Default.Tune,
                                contentDescription = null,
                                tint = Color.White
                            )
                        }
                    }
                }
            }
        },

        bottomBar = {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 18.dp),
                contentAlignment = Alignment.Center
            ) {

                NavigationBar(
                    modifier = Modifier
                        .fillMaxWidth(0.92f)
                        .height(78.dp)
                        .clip(RoundedCornerShape(28.dp)),

                    containerColor = Color.White,
                    tonalElevation = 12.dp
                ) {

                    // HOME BUTTON
                    NavigationBarItem(
                        selected = true,
                        onClick = {
                            navController.navigate("home")
                        },

                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFF2E7D32),
                            selectedTextColor = Color(0xFF2E7D32),
                            unselectedIconColor = Color.Gray,
                            unselectedTextColor = Color.Gray,
                            indicatorColor = Color(0x142E7D32)
                        ),

                        icon = {
                            Icon(
                                imageVector = Icons.Default.Home,
                                contentDescription = "Home",
                                modifier = Modifier.size(28.dp)
                            )
                        },

                        label = {
                            Text(
                                text = "Home",
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    )

                    // PROFILE BUTTON
                    NavigationBarItem(
                        selected = false,
                        onClick = {
                            navController.navigate("profile")
                        },

                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFF2E7D32),
                            selectedTextColor = Color(0xFF2E7D32),
                            unselectedIconColor = Color.Gray,
                            unselectedTextColor = Color.Gray,
                            indicatorColor = Color(0x142E7D32)
                        ),

                        icon = {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = "Profile",
                                modifier = Modifier.size(28.dp)
                            )
                        },

                        label = {
                            Text(
                                text = "Profile",
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    )
                }
            }
        }

    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {


            Column(
                modifier = Modifier
                    .padding(5.dp)
            ) {

                ///
                val filteredRecipes = recipes.filter {

                    it.title.contains(searchText, ignoreCase = true)
                }
                ///


                //Meal Category.
                Text(
                    text = "Check out some Breakfast Options.",

                    )


                ////
                LazyRow {

                    items(filteredRecipes.size) { index ->

                        val recipe = filteredRecipes[index]

                        RecipeCard(
                            title = recipe.title,
                            image = recipe.imageRes,
                            route = "recipe_detail/${recipe.id}",
                            navController = navController
                        )

                        Spacer(modifier = Modifier.width(8.dp))
                    }
                }
                ////

                //1st LazyRow here. Insert the 1st category here.
                LazyRow() {
                    item {
                        Card(
                            modifier = Modifier
                                .width(180.dp)
                                .height(220.dp)
                        ) {
                            Box() {
                                Image(
                                    painter = painterResource(id = img),
                                    contentDescription = "",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )

                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(
                                            Brush.verticalGradient(
                                                listOf(
                                                    Color.Transparent,
                                                    Color.Black.copy(alpha = 0.7f)
                                                )
                                            )
                                        )
                                )

                                Column(
                                    modifier = Modifier
                                        .align(Alignment.BottomStart)
                                        .padding(10.dp)
                                ) {
                                    Text(
                                        text = "Bacon",
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 15.sp
                                    )

                                    Spacer(modifier = Modifier.height(2.dp))

                                    Button(
                                        onClick = { navController.navigate("recipe_detail/1") },
                                        modifier = Modifier
                                            .width(120.dp)
                                            .height(35.dp)
                                    ) {
                                        Text(
                                            text = "View Recipe",
                                            fontSize = 12.sp,
                                        )
                                    }
                                }
                            }
                        }
                        Spacer(modifier = Modifier.width(6.dp))
                    }
                    //End of Item.

                    //2nd item here in an item.
                }
                //End of Lazy row.

                Spacer(modifier = Modifier.height(16.dp))

                ////categories to be pasted here in lazy rows

                Spacer(modifier = Modifier.height(16.dp))


            }
        }

    }
}


@Preview(showBackground = true)
@Composable

fun HomeScreenPreview(){

    HomeScreen(rememberNavController(),)

}