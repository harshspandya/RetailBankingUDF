package com.ltm.retailbanking.domain.model

enum class AccountType(val displayName: String) {
  CURRENT("Current Account"),
  SAVINGS("Savings Account"),
  CREDIT_CARD("Credit Card")
}

data class BankAccount(
  val id: String,
  val type: AccountType,
  val maskedNumber: String,
  val formattedBalance: String,
  val sortCodeOrLimit: String,
  val status: String
)