package com.ltm.retailbanking.domain.usecase

import com.ltm.retailbanking.data.repository.AuthRepositoryImpl
import com.ltm.retailbanking.domain.model.LoginValidationResult
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class ValidateAndLoginUseCaseTest {

  private lateinit var authRepository: AuthRepositoryImpl
  private lateinit var useCase: ValidateAndLoginUseCase

  @Before
  fun setUp() {
    authRepository = AuthRepositoryImpl()
    useCase = ValidateAndLoginUseCase(authRepository)
  }

  @Test
  fun `empty username and password returns field validation errors`() {
    val result = useCase(username = "   ", password = "")

    assertTrue(result is LoginValidationResult.ValidationError)
    val error = result as LoginValidationResult.ValidationError
    assertEquals("Username is required", error.usernameError)
    assertEquals("Password is required", error.passwordError)
    assertFalse(authRepository.isLoggedIn.value)
  }

  @Test
  fun `invalid credentials returns general error and keeps logged out`() {
    val result = useCase(username = "wronguser", password = "WrongPassword")

    assertTrue(result is LoginValidationResult.ValidationError)
    val error = result as LoginValidationResult.ValidationError
    assertTrue(error.generalError?.contains("Invalid username or password") == true)
    assertFalse(authRepository.isLoggedIn.value)
  }

  @Test
  fun `valid credentials succeed and update session state`() {
    val result = useCase(username = " testuser ", password = "Password123")

    assertEquals(LoginValidationResult.Success, result)
    assertTrue(authRepository.isLoggedIn.value)
  }
}