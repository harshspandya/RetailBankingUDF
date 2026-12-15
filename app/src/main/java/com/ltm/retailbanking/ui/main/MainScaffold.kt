package com.ltm.retailbanking.ui.main

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.ltm.retailbanking.ui.cards.CardsScreen
import com.ltm.retailbanking.ui.home.HomeScreen
import com.ltm.retailbanking.ui.home.HomeUiState
import com.ltm.retailbanking.ui.navigation.BottomNavItem
import com.ltm.retailbanking.ui.navigation.MainTabRoute
import com.ltm.retailbanking.ui.payments.PaymentsScreen
import com.ltm.retailbanking.ui.profile.ProfileScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScaffold(
  homeUiState: HomeUiState,
  onRefreshAccounts: () -> Unit,
  onRetryAccounts: () -> Unit,
  onAccountClick: (String) -> Unit,
  onLogout: () -> Unit
) {
  val tabNavController = rememberNavController()
  val backStackEntry by tabNavController.currentBackStackEntryAsState()
  val currentDestination = backStackEntry?.destination

  val currentTitle = BottomNavItem.entries.firstOrNull { item ->
    currentDestination?.hierarchy?.any { it.hasRoute(item.route::class) } == true
  }?.label ?: "Sterling Crest Bank"

  Scaffold(
    topBar = {
      TopAppBar(title = { Text(currentTitle) })
    },
    bottomBar = {
      NavigationBar {
        BottomNavItem.entries.forEach { item ->
          val selected = currentDestination?.hierarchy?.any {
            it.hasRoute(item.route::class)
          } == true

          NavigationBarItem(
            selected = selected,
            onClick = {
              tabNavController.navigate(item.route) {
                popUpTo(tabNavController.graph.findStartDestination().id) {
                  saveState = true
                }
                launchSingleTop = true
                restoreState = true
              }
            },
            icon = { Icon(item.icon, contentDescription = item.label) },
            label = { Text(item.label) }
          )
        }
      }
    }
  ) { innerPadding ->
    NavHost(
      navController = tabNavController,
      startDestination = MainTabRoute.Home,
      modifier = Modifier.padding(innerPadding)
    ) {
      composable<MainTabRoute.Home> {
        HomeScreen(
          uiState = homeUiState,
          onRefresh = onRefreshAccounts,
          onRetry = onRetryAccounts,
          onAccountClick = { account -> onAccountClick(account.id) }
        )
      }
      composable<MainTabRoute.Payments> {
        PaymentsScreen()
      }
      composable<MainTabRoute.Cards> {
        CardsScreen()
      }
      composable<MainTabRoute.Profile> {
        ProfileScreen(
          uiState = homeUiState,
          onLogoutClick = onLogout
        )
      }
    }
  }
}