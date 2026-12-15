package com.ltm.retailbanking.domain.repository

import kotlinx.coroutines.flow.StateFlow

interface AuthRepository {
    val isLoggedIn: StateFlow<Boolean>

    fun authenticate(username: String, password: String): Boolean

    fun logout()
}