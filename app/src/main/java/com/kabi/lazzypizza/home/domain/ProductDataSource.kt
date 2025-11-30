package com.kabi.lazzypizza.home.domain

import com.kabi.lazzypizza.home.domain.model.Product
import com.kabi.lazzypizza.home.domain.model.Topping

interface ProductDataSource {
    suspend fun getProductList(): List<Product>

    suspend fun getProductById(productId: String): Product?

    suspend fun getToppings(): List<Topping>
}