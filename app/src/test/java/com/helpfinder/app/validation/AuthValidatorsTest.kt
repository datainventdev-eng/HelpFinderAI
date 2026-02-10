package com.helpfinder.app.validation

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AuthValidatorsTest {
    @Test
    fun validateSignIn_acceptsValidInput() {
        val result = AuthValidators.validateSignIn(
            email = "user@example.com",
            password = "password123"
        )

        assertTrue(result.isValid)
    }

    @Test
    fun validateSignIn_rejectsInvalidEmail() {
        val result = AuthValidators.validateSignIn(
            email = "userexample.com",
            password = "password123"
        )

        assertFalse(result.isValid)
    }

    @Test
    fun validateSignIn_rejectsShortPassword() {
        val result = AuthValidators.validateSignIn(
            email = "user@example.com",
            password = "short"
        )

        assertFalse(result.isValid)
    }

    @Test
    fun validateSignUp_acceptsValidInput() {
        val result = AuthValidators.validateSignUp(
            fullName = "Ada Lovelace",
            email = "ada@example.com",
            phone = "+1 (555) 123-4567",
            password = "securePass1",
            confirmPassword = "securePass1"
        )

        assertTrue(result.isValid)
    }

    @Test
    fun validateSignUp_rejectsBlankName() {
        val result = AuthValidators.validateSignUp(
            fullName = " ",
            email = "ada@example.com",
            phone = "5551234567",
            password = "securePass1",
            confirmPassword = "securePass1"
        )

        assertFalse(result.isValid)
    }

    @Test
    fun validateSignUp_rejectsInvalidPhone() {
        val result = AuthValidators.validateSignUp(
            fullName = "Ada Lovelace",
            email = "ada@example.com",
            phone = "12",
            password = "securePass1",
            confirmPassword = "securePass1"
        )

        assertFalse(result.isValid)
    }

    @Test
    fun validateSignUp_rejectsPasswordMismatch() {
        val result = AuthValidators.validateSignUp(
            fullName = "Ada Lovelace",
            email = "ada@example.com",
            phone = "5551234567",
            password = "securePass1",
            confirmPassword = "securePass2"
        )

        assertFalse(result.isValid)
    }
}
