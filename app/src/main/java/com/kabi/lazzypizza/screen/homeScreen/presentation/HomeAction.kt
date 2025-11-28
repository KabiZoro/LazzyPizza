package com.kabi.lazzypizza.screen.homeScreen.presentation

sealed interface HomeAction {
    data class OnSearchQueryChange(val query: String) : HomeAction
    data class OnCategoryClick(val categoryId: Int) : HomeAction
    data class OnQuantityChange(val itemId: Int, val quantity: Int) : HomeAction
}