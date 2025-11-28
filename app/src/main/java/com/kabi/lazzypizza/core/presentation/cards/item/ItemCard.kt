package com.kabi.lazzypizza.core.presentation.cards.item

data class ItemCard(
    val id: Int,
    val name: String,
    val description: String? = null,
    val price: String,
    val image: Int
)