package com.example.printxpress.utils

import android.util.Patterns

object ValidationUtils {
    fun isValidEmail(email: String): Boolean = Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()
    fun isValidPhone(phone: String): Boolean = phone.filter(Char::isDigit).length >= 9
    fun isStrongPassword(password: String): Boolean = password.length >= 8
    fun isPositiveQuantity(quantity: String): Boolean = quantity.toIntOrNull()?.let { it > 0 } == true
}
