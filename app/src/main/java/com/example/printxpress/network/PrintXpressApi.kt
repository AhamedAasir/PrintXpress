package com.example.printxpress.network

import com.example.printxpress.models.Order
import com.example.printxpress.models.Product
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface PrintXpressApi {
    @GET("products")
    suspend fun fetchProducts(): List<Product>

    @POST("orders")
    suspend fun submitOrder(@Body order: Order): Order
}
