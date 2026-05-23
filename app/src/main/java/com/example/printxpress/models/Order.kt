package com.example.printxpress.models

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class OrderStatus {
    PROCESSING,
    PRINTING,
    READY_FOR_PICKUP,
    DELIVERED,
    CANCELLED
}

@Entity(tableName = "orders")
data class Order(
    @PrimaryKey val id: String,
    val userId: String,
    val productId: String,
    val productName: String,
    val quantity: Int,
    val material: String,
    val size: String,
    val paperType: String,
    val fulfillmentType: String,
    val customText: String,
    val artworkUrl: String?,
    val deliveryAddress: String?,
    val status: OrderStatus = OrderStatus.PROCESSING,
    val totalPrice: Double,
    val createdAt: Long = System.currentTimeMillis()
)
