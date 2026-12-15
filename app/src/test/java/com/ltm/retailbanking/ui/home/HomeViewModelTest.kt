package com.ltm.retailbanking.ui.home

import app.cash.turbine.test
import com.ltm.retailbanking.domain.model.AccountSummary
import com.ltm.retailbanking.domain.model.AccountType
import com.ltm.retailbanking.domain.model.BankAccount
import com.ltm.retailbanking.domain.model.Customer
import com.ltm.retailbanking.domain.repository.AuthRepository
import com.ltm.retailbanking.domain.usecase.GetAccountSummaryUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

  private val testDispatcher = StandardTestDispatcher()
  private val getAccountSummaryUseCase: GetAccountSummaryUseCase = mockk()
  private val authRepository: AuthRepository = mockk(relaxed = true)

  @Before
  fun setUp() {
    Dispatchers.setMain(testDispatcher)
  }

  @After
  fun tearDown() {
    Dispatchers.resetMain()
  }

  @Test
  fun `initial load emits Loading then Success and fetches only once`() = runTest {
    val expectedSummary = AccountSummary(
      customer = Customer(1, "Leanne Graham", "Bret", "Sincere@april.biz", "", ""),
      accounts = listOf(
        BankAccount("1", AccountType.CURRENT, "**** 1234", "£5,250.00", "", "Active")
      )
    )
    coEvery { getAccountSummaryUseCase() } returns Result.success(expectedSummary)

    val viewModel = HomeViewModel(getAccountSummaryUseCase, authRepository)

    viewModel.uiState.test {
      assertEquals(HomeUiState.Loading, awaitItem())
      testDispatcher.scheduler.advanceUntilIdle()
      val success = awaitItem() as HomeUiState.Success
      assertEquals("Leanne Graham", success.summary.customer.name)
      cancelAndIgnoreRemainingEvents()
    }

    coVerify(exactly = 1) { getAccountSummaryUseCase() }
  }

  @Test
  fun `api failure emits Error state with message`() = runTest {
    coEvery { getAccountSummaryUseCase() } returns Result.failure(
      IllegalStateException("Network error")
    )

    val viewModel = HomeViewModel(getAccountSummaryUseCase, authRepository)

    viewModel.uiState.test {
      assertEquals(HomeUiState.Loading, awaitItem())
      testDispatcher.scheduler.advanceUntilIdle()
      val error = awaitItem()
      assertTrue(error is HomeUiState.Error)
      assertEquals("Network error", (error as HomeUiState.Error).message)
      cancelAndIgnoreRemainingEvents()
    }
  }
}