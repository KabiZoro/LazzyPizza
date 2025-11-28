package com.kabi.lazzypizza.screen.homeScreen.presentation

import com.kabi.lazzypizza.core.presentation.cards.item.ItemCard

data class HomeState(
    val searchQuery: String = "",
    val selectedCategory: Int? = 0,
    val filteredCategories: List<List<ItemCard>> = emptyList(),
    val quantities: Map<Int, Int> = emptyMap(),
    val allCategories: List<List<ItemCard>> = emptyList()
)
