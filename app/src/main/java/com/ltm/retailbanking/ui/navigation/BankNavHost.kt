package com.ltm.retailbanking.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.ltm.retailbanking.ui.accountdetail.AccountDetailScreen
import com.ltm.retailbanking.ui.home.HomeViewModel
import com.ltm.retailbanking.ui.home.findAccountById
import com.ltm.retailbanking.ui.login.LoginRoute
import com.ltm.retailbanking.ui.main.MainScaffold
import com.ltm.retailbanking.ui.splash.SplashScreen

@Composable
fun BankNavHost() {
  val navController = rememberNavController()

  NavHost(
    navController = navController,
    startDestination = AppRoute.Splash
  ) {
    composable<AppRoute.Splash> {
      SplashScreen(
        onFinished = {
          navController.navigate(AppRoute.Login) {
            popUpTo<AppRoute.Splash> { inclusive = true }
          }
        }
      )
    }

    composable<AppRoute.Login> {
      LoginRoute(
        onLoginSuccess = {
          navController.navigate(AppRoute.MainGraph) {
            popUpTo<AppRoute.Login> { inclusive = true }
          }
        }
      )
    }

    composable<AppRoute.MainGraph> { entry ->
      // Scoped to MainGraph so tab switches never recreate HomeViewModel or re-hit /users
      val homeViewModel: HomeViewModel = hiltViewModel(entry)
      val uiState by homeViewModel.uiState.collectAsStateWithLifecycle()

      MainScaffold(
        homeUiState = uiState,
        onRefreshAccounts = { homeViewModel.loadAccountSummary(isRefresh = true) },
        onRetryAccounts = { homeViewModel.loadAccountSummary(isRefresh = false) },
        onAccountClick = { accountId ->
          navController.navigate(AppRoute.AccountDetail(accountId))
        },
        onLogout = {
          homeViewModel.logout()
          navController.navigate(AppRoute.Login) {
            popUpTo<AppRoute.MainGraph> { inclusive = true }
          }
        }
      )
    }

    composable<AppRoute.AccountDetail> { backStackEntry ->
      val route = backStackEntry.toRoute<AppRoute.AccountDetail>()
      val mainGraphEntry = remember(backStackEntry) {
        navController.getBackStackEntry<AppRoute.MainGraph>()
      }
      val homeViewModel: HomeViewModel = hiltViewModel(mainGraphEntry)
      val uiState by homeViewModel.uiState.collectAsStateWithLifecycle()

      AccountDetailScreen(
        account = uiState.findAccountById(route.accountId),
        onNavigateBack = { navController.popBackStack() }
      )
    }
  }
}