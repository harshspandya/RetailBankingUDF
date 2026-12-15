package com.ltm.retailbanking.ui.login

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.ltm.retailbanking.ui.theme.RetailBankTheme
import org.junit.Rule
import org.junit.Test

class LoginScreenTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun emptyCredentials_displaysValidationErrors() {
    composeTestRule.setContent {
      RetailBankTheme {
        LoginScreen(
          uiState = LoginUiState(
            usernameError = "Username is required",
            passwordError = "Password is required"
          ),
          onUsernameChanged = {},
          onPasswordChanged = {},
          onTogglePasswordVisibility = {},
          onLoginClick = {}
        )
      }
    }

    composeTestRule.onNodeWithText("Username is required").assertIsDisplayed()
    composeTestRule.onNodeWithText("Password is required").assertIsDisplayed()
    composeTestRule.onNodeWithTag("login_button").performClick()
  }
}