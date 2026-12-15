package com.ltm.retailbanking.domain.usecase

import com.ltm.retailbanking.domain.model.AccountSummary
import com.ltm.retailbanking.domain.repository.BankingRepository
import javax.inject.Inject

class GetAccountSummaryUseCase @Inject constructor(
  private val bankingRepository: BankingRepository
) {
  suspend operator fun invoke(): Result<AccountSummary> {
    return bankingRepository.getAccountSummary()
  }
}