package com.ltm.retailbanking.data.repository

import com.ltm.retailbanking.data.local.MockAccountDataSource
import com.ltm.retailbanking.data.remote.BankingApiService
import com.ltm.retailbanking.data.remote.dto.AddressDto
import com.ltm.retailbanking.data.remote.dto.UserDto
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.io.IOException

class BankingRepositoryImplTest {

  private lateinit var apiService: BankingApiService
  private lateinit var repository: BankingRepositoryImpl

  @Before
  fun setUp() {
    apiService = mockk()
    repository = BankingRepositoryImpl(apiService, MockAccountDataSource())
  }

  @Test
  fun `getAccountSummary maps first user and attaches 3 mocked accounts`() = runTest {
    coEvery { apiService.getUsers() } returns listOf(
      UserDto(
        id = 1,
        name = "Leanne Graham",
        username = "Bret",
        email = "Sincere@april.biz",
        phone = "1-770-736-8031",
        address = AddressDto(city = "Gwenborough")
      ),
      UserDto(
        id = 2,
        name = "Ervin Howell",
        username = "Antonette",
        email = "Shanna@melissa.tv"
      )
    )

    val result = repository.getAccountSummary()

    assertTrue(result.isSuccess)
    val summary = result.getOrThrow()
    assertEquals("Leanne Graham", summary.customer.name)
    assertEquals("Bret", summary.customer.username)
    assertEquals(3, summary.accounts.size)
    assertEquals("**** 1234", summary.accounts.first().maskedNumber)
    assertEquals("£5,250.00", summary.accounts.first().formattedBalance)
  }

  @Test
  fun `getAccountSummary returns failure when network throws IOException`() = runTest {
    coEvery { apiService.getUsers() } throws IOException("Timeout")

    val result = repository.getAccountSummary()

    assertTrue(result.isFailure)
    assertTrue(
      result.exceptionOrNull()?.message?.contains("Unable to reach banking servers") == true
    )
  }
}