package com.ltm.retailbanking.ui.login

data class LoginUiState(
  val username: String = "",
  val password: String = "",
  val usernameError: String? = null,
  val passwordError: String? = null,
  val generalError: String? = null,
  val isPasswordVisible: Boolean = false
)