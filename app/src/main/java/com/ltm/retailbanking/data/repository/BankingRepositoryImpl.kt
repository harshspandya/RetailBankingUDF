package com.ltm.retailbanking.data.repository

import com.ltm.retailbanking.data.local.MockAccountDataSource
import com.ltm.retailbanking.data.remote.BankingApiService
import com.ltm.retailbanking.domain.model.AccountSummary
import com.ltm.retailbanking.domain.repository.BankingRepository
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class BankingRepositoryImpl @Inject constructor(
  private val apiService: BankingApiService,
  private val mockAccountDataSource: MockAccountDataSource
) : BankingRepository {

  override suspend fun getAccountSummary(): Result<AccountSummary> {
    return try {
      val users = apiService.getUsers()
      val primaryUser = users.firstOrNull()
        ?: return Result.failure(IllegalStateException("No customer profile returned from server."))

      Result.success(
        AccountSummary(
          customer = primaryUser.toDomain(),
          accounts = mockAccountDataSource.getMockAccounts()
        )
      )
    } catch (e: IOException) {
      Result.failure(
        IOException("Unable to reach banking servers. Please check your internet connection.", e)
      )
    } catch (e: HttpException) {
      Result.failure(
        IllegalStateException("Server error (${e.code()}). Please try again shortly.", e)
      )
    } catch (e: Exception) {
      Result.failure(
        IllegalStateException("Unexpected error loading your account summary.", e)
      )
    }
  }
}