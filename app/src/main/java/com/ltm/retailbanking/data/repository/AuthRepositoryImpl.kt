package com.ltm.retailbanking.data.repository

import com.ltm.retailbanking.domain.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor() : AuthRepository {

    private val _isLoggedIn = MutableStateFlow(false)
    override val isLoggedIn: StateFlow<Boolean> = _isLoggedIn.asStateFlow()

    override fun authenticate(username: String, password: String): Boolean {
        val isValid = username == MOCK_USERNAME && password == MOCK_PASSWORD
        if (isValid) {
            _isLoggedIn.value = true
        }
        return isValid
    }

    override fun logout() {
        _isLoggedIn.value = false
    }

    private companion object {
        const val MOCK_USERNAME = "testuser"
        const val MOCK_PASSWORD = "Password123"
    }
}