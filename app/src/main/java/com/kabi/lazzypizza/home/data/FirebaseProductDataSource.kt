package com.kabi.lazzypizza.home.data

import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import com.kabi.lazzypizza.core.data.util.toObjectsWithId
import com.kabi.lazzypizza.home.data.domain.mappers.toProduct
import com.kabi.lazzypizza.home.data.domain.model.ProductDto
import com.kabi.lazzypizza.home.domain.ProductDataSource
import com.kabi.lazzypizza.home.domain.model.Product
import com.kabi.lazzypizza.home.domain.model.Topping
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext

object FirebaseProductDataSource: ProductDataSource {
    private val db = Firebase.firestore

    override suspend fun getProductList(): List<Product> {
        return try {
            withContext(Dispatchers.IO) {
                val result = db
                    .collection("menuItem")
                    .get().await()
                result.toObjectsWithId<ProductDto>().map { it.toProduct() }

            }

        } catch (e: Exception) {
            if (e is CancellationException) {
                throw e
            }
            e.printStackTrace()
            emptyList()
        }
    }

    override suspend fun getProductById(productId: String): Product? {
        TODO("Not yet implemented")
    }

    override suspend fun getToppings(): List<Topping> {
        TODO("Not yet implemented")
    }
}