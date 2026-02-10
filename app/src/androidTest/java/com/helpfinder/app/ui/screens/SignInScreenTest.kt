package com.helpfinder.app.ui.screens

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class SignInScreenTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun signInScreen_displaysFieldsAndActions() {
        composeRule.setContent {
            SignInScreen(onSignIn = {}, onSignUp = {})
        }

        composeRule.onNodeWithTag("sign_in_email").assertIsDisplayed()
        composeRule.onNodeWithTag("sign_in_password").assertIsDisplayed()
        composeRule.onNodeWithTag("sign_in_button").assertIsDisplayed()
        composeRule.onNodeWithText("Forgot password?").assertIsDisplayed()
        composeRule.onNodeWithText("Sign up").assertIsDisplayed()
    }

    @Test
    fun signInScreen_allowsInputAndSignIn() {
        var signInClicked = false
        composeRule.setContent {
            SignInScreen(onSignIn = { signInClicked = true }, onSignUp = {})
        }

        composeRule.onNodeWithTag("sign_in_email").performTextInput("test@example.com")
        composeRule.onNodeWithTag("sign_in_email").assertTextContains("test@example.com")
        composeRule.onNodeWithTag("sign_in_password").performTextInput("password123")
        composeRule.onNodeWithTag("sign_in_password").assertTextContains("password123")
        composeRule.onNodeWithTag("sign_in_button").performClick()

        assertTrue(signInClicked)
    }

    @Test
    fun signInScreen_signUpCallsCallback() {
        var signUpClicked = false
        composeRule.setContent {
            SignInScreen(onSignIn = {}, onSignUp = { signUpClicked = true })
        }

        composeRule.onNodeWithText("Sign up").performClick()

        assertTrue(signUpClicked)
    }
}
