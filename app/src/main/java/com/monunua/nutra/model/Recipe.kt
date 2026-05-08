package com.monunua.nutra.model

import com.monunua.nutra.R

data class Recipe(
    val id: Int,
    val title: String,
    val imageRes: Int,
    val calories: Int,
    val ingredients: String,
    val instructions: String,
)

fun getRecipeById(id: Int): Recipe {
    return recipes.firstOrNull { it.id == id }
        ?: recipes[0] // fallback
}

val recipes = listOf(
    Recipe(1, "Bacon", R.drawable.img,  300, "Crispy fried bacon","jjj"),
    Recipe(2, "Eggs", R.drawable.img, 200,"Soft scrambled eggs","jjjj"),

)

