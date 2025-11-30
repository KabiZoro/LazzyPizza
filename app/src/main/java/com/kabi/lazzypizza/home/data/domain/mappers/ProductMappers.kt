package com.kabi.lazzypizza.home.data.domain.mappers

import com.kabi.lazzypizza.BuildConfig
import com.kabi.lazzypizza.home.data.domain.model.ProductDto
import com.kabi.lazzypizza.home.domain.model.Category
import com.kabi.lazzypizza.home.domain.model.Product

fun ProductDto.toProduct(): Product {
    return Product(
        id = id,
        name = name,
        price = price,
        photoUrl = BuildConfig.IMAGE_BASE_URL + image,
        category = Category.entries.first { it.title == category },
        ingredients = ingredients,
        isAlreadyInCart = false,
        toppings = emptyList(),
        totalAmount = price,
        itemCount = 0,
    )
}