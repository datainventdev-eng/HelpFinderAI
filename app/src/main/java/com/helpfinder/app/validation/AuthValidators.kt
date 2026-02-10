package com.helpfinder.app.validation

data class ValidationResult(
    val isValid: Boolean,
    val errors: List<String>
)

object AuthValidators {
    private const val MIN_PASSWORD_LENGTH = 8

    fun validateSignIn(email: String, password: String): ValidationResult {
        val errors = mutableListOf<String>()

        if (!isEmailValid(email)) {
            errors.add("Invalid email")
        }
        if (password.length < MIN_PASSWORD_LENGTH) {
            errors.add("Password must be at least $MIN_PASSWORD_LENGTH characters")
        }

        return ValidationResult(errors.isEmpty(), errors)
    }

    fun validateSignUp(
        fullName: String,
        email: String,
        phone: String,
        password: String,
        confirmPassword: String
    ): ValidationResult {
        val errors = mutableListOf<String>()

        if (fullName.isBlank()) {
            errors.add("Full name is required")
        }
        if (!isEmailValid(email)) {
            errors.add("Invalid email")
        }
        if (!isPhoneValid(phone)) {
            errors.add("Invalid phone number")
        }
        if (password.length < MIN_PASSWORD_LENGTH) {
            errors.add("Password must be at least $MIN_PASSWORD_LENGTH characters")
        }
        if (password != confirmPassword) {
            errors.add("Passwords do not match")
        }

        return ValidationResult(errors.isEmpty(), errors)
    }

    private fun isEmailValid(email: String): Boolean {
        val trimmed = email.trim()
        return trimmed.contains('@') && trimmed.contains('.') && trimmed.indexOf('@') < trimmed.lastIndexOf('.')
    }

    private fun isPhoneValid(phone: String): Boolean {
        val digits = phone.filter { it.isDigit() }
        return digits.length >= 7
    }
}
