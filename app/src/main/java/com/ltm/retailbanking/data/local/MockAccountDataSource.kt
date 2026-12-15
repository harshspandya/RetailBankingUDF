package com.ltm.retailbanking.data.local

import com.ltm.retailbanking.domain.model.AccountType
import com.ltm.retailbanking.domain.model.BankAccount
import javax.inject.Inject

class MockAccountDataSource @Inject constructor() {
  fun getMockAccounts(): List<BankAccount> = listOf(
    BankAccount(
      id = "acc_current_1234",
      type = AccountType.CURRENT,
      maskedNumber = "**** 1234",
      formattedBalance = "£5,250.00",
      sortCodeOrLimit = "Sort Code: 20-45-88",
      status = "Active"
    ),
    BankAccount(
      id = "acc_savings_5678",
      type = AccountType.SAVINGS,
      maskedNumber = "**** 5678",
      formattedBalance = "£12,750.00",
      sortCodeOrLimit = "AER: 4.25% Variable",
      status = "Active"
    ),
    BankAccount(
      id = "acc_credit_9012",
      type = AccountType.CREDIT_CARD,
      maskedNumber = "**** 9012",
      formattedBalance = "£1,200.00",
      sortCodeOrLimit = "Credit Limit: £5,000.00",
      status = "Active"
    )
  )
}