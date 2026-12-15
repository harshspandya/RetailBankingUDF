package com.ltm.retailbanking.ui.home

import com.ltm.retailbanking.domain.model.AccountSummary
import com.ltm.retailbanking.domain.model.BankAccount

sealed interface HomeUiState {
  data object Loading : HomeUiState
  data class Success(
    val summary: AccountSummary,
    val isRefreshing: Boolean = false
  ) : HomeUiState
  data class Error(val message: String) : HomeUiState
}

fun HomeUiState.findAccountById(accountId: String): BankAccount? {
  return (this as? HomeUiState.Success)
    ?.summary
    ?.accounts
    ?.firstOrNull { it.id == accountId }
}