package com.ltm.retailbanking.domain.usecase

import com.ltm.retailbanking.domain.model.LoginValidationResult
import com.ltm.retailbanking.domain.repository.AuthRepository
import javax.inject.Inject

class ValidateAndLoginUseCase @Inject constructor(
  private val authRepository: AuthRepository
) {
  operator fun invoke(username: String, password: String): LoginValidationResult {
    val trimmedUsername = username.trim()
    val usernameError = if (trimmedUsername.isBlank()) "Username is required" else null
    val passwordError = if (password.isBlank()) "Password is required" else null

    if (usernameError != null || passwordError != null) {
      return LoginValidationResult.ValidationError(
        usernameError = usernameError,
        passwordError = passwordError
      )
    }

    return if (authRepository.authenticate(trimmedUsername, password)) {
      LoginValidationResult.Success

    } else {
      LoginValidationResult.ValidationError(
        generalError = "Invalid username or password."
      )
    }
  }
}