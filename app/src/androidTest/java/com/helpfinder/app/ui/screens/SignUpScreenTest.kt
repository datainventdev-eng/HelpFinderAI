package com.helpfinder.app.ui.screens

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class SignUpScreenTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun signUpScreen_displaysFieldsAndActions() {
        composeRule.setContent {
            SignUpScreen(onBack = {}, onCreateAccount = {})
        }

        composeRule.onNodeWithTag("sign_up_back").assertIsDisplayed()
        composeRule.onNodeWithTag("sign_up_full_name").assertIsDisplayed()
        composeRule.onNodeWithTag("sign_up_email").assertIsDisplayed()
        composeRule.onNodeWithTag("sign_up_phone").assertIsDisplayed()
        composeRule.onNodeWithTag("sign_up_password").assertIsDisplayed()
        composeRule.onNodeWithTag("sign_up_confirm_password").assertIsDisplayed()
        composeRule.onNodeWithTag("sign_up_create_account").assertIsDisplayed()
    }

    @Test
    fun signUpScreen_allowsInputAndCreateAccount() {
        var createClicked = false
        composeRule.setContent {
            SignUpScreen(onBack = {}, onCreateAccount = { createClicked = true })
        }

        composeRule.onNodeWithTag("sign_up_full_name").performTextInput("Ada Lovelace")
        composeRule.onNodeWithTag("sign_up_full_name").assertTextContains("Ada Lovelace")
        composeRule.onNodeWithTag("sign_up_email").performTextInput("ada@example.com")
        composeRule.onNodeWithTag("sign_up_email").assertTextContains("ada@example.com")
        composeRule.onNodeWithTag("sign_up_phone").performTextInput("5551234567")
        composeRule.onNodeWithTag("sign_up_phone").assertTextContains("5551234567")
        composeRule.onNodeWithTag("sign_up_password").performTextInput("securePass1")
        composeRule.onNodeWithTag("sign_up_password").assertTextContains("securePass1")
        composeRule.onNodeWithTag("sign_up_confirm_password").performTextInput("securePass1")
        composeRule.onNodeWithTag("sign_up_confirm_password").assertTextContains("securePass1")

        composeRule.onNodeWithTag("sign_up_create_account").performClick()

        assertTrue(createClicked)
    }

    @Test
    fun signUpScreen_backCallsCallback() {
        var backClicked = false
        composeRule.setContent {
            SignUpScreen(onBack = { backClicked = true }, onCreateAccount = {})
        }

        composeRule.onNodeWithTag("sign_up_back").performClick()

        assertTrue(backClicked)
    }
}
