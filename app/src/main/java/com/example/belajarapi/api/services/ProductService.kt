package com.example.belajarapi.api.services

import com.example.belajarapi.api.model.ProductResponse
import retrofit2.Call
import retrofit2.http.GET

interface ProductService {
    @GET("products")
    fun getAll(): Call<ProductResponse>
}