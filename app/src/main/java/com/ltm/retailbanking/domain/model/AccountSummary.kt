package com.ltm.retailbanking.domain.model

data class AccountSummary(
  val customer: Customer,
  val accounts: List<BankAccount>
)