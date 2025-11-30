package com.kabi.lazzypizza.home.domain.model

data class Topping(
    val id: String,
    val name: String,
    val price: Double,
    val fullImage: String,
    val totalItemCountInCart: Int = 0,
)