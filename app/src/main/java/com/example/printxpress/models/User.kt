package com.example.printxpress.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey val uid: String,
    val fullName: String,
    val email: String,
    val phone: String,
    val defaultAddress: String = ""
)
