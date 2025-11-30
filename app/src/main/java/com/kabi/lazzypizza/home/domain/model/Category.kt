package com.kabi.lazzypizza.home.domain.model

enum class Category(val title: String, val order: Int) {
    PIZZA("Pizza",1),
    DRINKS("Drinks",2),
    SAUCES("Sauces",3),
    ICE_CREAM("Ice Cream",4),
}