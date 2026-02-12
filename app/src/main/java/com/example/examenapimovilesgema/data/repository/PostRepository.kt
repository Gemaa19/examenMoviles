package com.example.examenapimovilesgema.data.repository

import com.example.examenapimovilesgema.data.model.Product
import com.example.examenapimovilesgema.data.remote.ProductApi

class PostRepository(
    private val api: ProductApi
) {
    suspend fun getProducts(page: Int = 1): List<Product> {
        return api.getProducts(page).results
    }
}


