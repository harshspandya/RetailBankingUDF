package com.ltm.retailbanking.domain.repository

import com.ltm.retailbanking.domain.model.AccountSummary

interface BankingRepository {
    suspend fun getAccountSummary(): Result<AccountSummary>
}