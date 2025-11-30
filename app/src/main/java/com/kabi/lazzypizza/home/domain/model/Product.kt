package com.kabi.lazzypizza.home.domain.model

data class Product(
    val id: String,
    val name: String,
    val price: Double,
    val photoUrl: String,
    val category: Category,
    val ingredients: List<String>,
    val isAlreadyInCart: Boolean,
    val toppings: List<Topping>,
    val totalAmount: Double,
    val itemCount: Int
)