package com.example.agrivault.utils

object ValidationUtils {

    fun validateAmount(amount: String): Boolean {
        val amountRegex = "^[0-9]+(\\.[0-9]+)?$".toRegex()
        return amount.matches(amountRegex)
    }

    fun validateDate(timestamp: Long): Boolean {
        val currentMillis = System.currentTimeMillis()
        return timestamp <= currentMillis
    }

    fun validateTitle(title: String): Boolean {
        val trimmedTitle = title.trim()
        return trimmedTitle.isNotEmpty() && trimmedTitle.length >= 2
    }

    fun sanitizeInput(input: String): String {
        return input.trim().replace("\\s+".toRegex(), " ")
    }
}
