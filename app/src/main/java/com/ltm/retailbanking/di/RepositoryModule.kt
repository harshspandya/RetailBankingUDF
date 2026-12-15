package com.ltm.retailbanking.di

import com.ltm.retailbanking.data.repository.AuthRepositoryImpl
import com.ltm.retailbanking.data.repository.BankingRepositoryImpl
import com.ltm.retailbanking.domain.repository.AuthRepository
import com.ltm.retailbanking.domain.repository.BankingRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

  @Binds
  @Singleton
  abstract fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository

  @Binds
  @Singleton
  abstract fun bindBankingRepository(impl: BankingRepositoryImpl): BankingRepository
}