package com.ltm.retailbanking.data.remote

import com.ltm.retailbanking.data.remote.dto.UserDto
import retrofit2.http.GET

interface BankingApiService {
  @GET("users")
  suspend fun getUsers(): List<UserDto>
}