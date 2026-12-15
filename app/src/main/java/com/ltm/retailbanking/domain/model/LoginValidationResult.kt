package com.ltm.retailbanking.domain.model

sealed interface LoginValidationResult {
  data object Success : LoginValidationResult
  data class ValidationError(
    val usernameError: String? = null,
    val passwordError: String? = null,
    val generalError: String? = null
  ) : LoginValidationResult
}