package com.example.examenapimovilesgema.data.remote

import com.example.examenapimovilesgema.data.model.PagedResponse
import com.example.examenapimovilesgema.data.model.Product
import retrofit2.http.GET
import retrofit2.http.Query

interface ProductApi {
    @GET("products")
    suspend fun getProducts(
        @Query("page") page: Int = 1
    ): PagedResponse<Product> // Usamos la nueva clase Product
}