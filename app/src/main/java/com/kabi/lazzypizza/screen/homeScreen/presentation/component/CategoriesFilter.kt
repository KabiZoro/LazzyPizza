package com.kabi.lazzypizza.screen.homeScreen.presentation.component

data class Category(
    val id: Int,
    val name: String
)

val categories = listOf(
    Category(
        id = 1,
        name = "Pizza"
    ),
    Category(
        id = 2,
        name = "Drinks"
    ),
    Category(
        id = 3,
        name = "Sauces"
    ),
    Category(
        id = 4,
        name = "Ice Cream"
    )
)
