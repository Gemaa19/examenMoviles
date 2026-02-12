package com.example.examenapimovilesgema.data.model

import com.squareup.moshi.Json

data class Product(
    @Json(name = "_id") val _id: String,
    val name: String,
    val description: String,
    val price: Double,
    val category: String,
    val active: Boolean,
    val image: String
)