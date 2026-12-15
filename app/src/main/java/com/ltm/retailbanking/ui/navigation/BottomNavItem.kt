package com.ltm.retailbanking.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.ui.graphics.vector.ImageVector

enum class BottomNavItem(
  val route: MainTabRoute,
  val label: String,
  val icon: ImageVector
) {
  HOME(MainTabRoute.Home, "Home", Icons.Filled.Home),
  PAYMENTS(MainTabRoute.Payments, "Payments", Icons.Filled.SwapHoriz),
  CARDS(MainTabRoute.Cards, "Cards", Icons.Filled.CreditCard),
  PROFILE(MainTabRoute.Profile, "Profile", Icons.Filled.Person)
}