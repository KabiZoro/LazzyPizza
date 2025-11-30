package com.kabi.lazzypizza.home.data.domain.model

import com.google.firebase.firestore.Exclude
import com.kabi.lazzypizza.core.data.util.HasId
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ProductDto(
    val name: String = "",
    val price: Double = 0.0,
    @SerialName("image")
    val image: String = "",
    val category: String = "",
    val ingredients: List<String> = emptyList(),
    @get:Exclude
    override var id: String = ""
) : HasId