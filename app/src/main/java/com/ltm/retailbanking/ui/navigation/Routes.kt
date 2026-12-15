package com.ltm.retailbanking.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface AppRoute {
  @Serializable data object Splash : AppRoute
  @Serializable data object Login : AppRoute
  @Serializable data object MainGraph : AppRoute
  @Serializable data class AccountDetail(val accountId: String) : AppRoute
}

@Serializable
sealed interface MainTabRoute {
  @Serializable data object Home : MainTabRoute
  @Serializable data object Payments : MainTabRoute
  @Serializable data object Cards : MainTabRoute
  @Serializable data object Profile : MainTabRoute
}