package com.example.printxpress.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class Product(
    @PrimaryKey val id: String,
    val name: String,
    val category: String,
    val description: String,
    val basePrice: Double,
    val specifications: String,
    val previewUrl: String = ""
)
