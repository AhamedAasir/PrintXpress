package com.example.printxpress.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "addresses")
data class Address(
    @PrimaryKey val id: String,
    val userId: String,
    val label: String,
    val line1: String,
    val city: String,
    val postalCode: String,
    val phone: String
)
