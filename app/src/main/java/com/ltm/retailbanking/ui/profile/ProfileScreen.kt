package com.ltm.retailbanking.ui.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ltm.retailbanking.ui.home.HomeUiState

@Composable
fun ProfileScreen(
  uiState: HomeUiState,
  onLogoutClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  val customer = (uiState as? HomeUiState.Success)?.summary?.customer

  Column(
    modifier = modifier
      .fillMaxSize()
      .padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp)
  ) {
    Text(
      text = "Customer Profile",
      style = MaterialTheme.typography.headlineSmall,
      fontWeight = FontWeight.Bold
    )

    Card(modifier = Modifier.fillMaxWidth()) {
      Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        if (customer != null) {
          ProfileField("Full Name", customer.name)
          ProfileField("Username", "@${customer.username}")
          ProfileField("Email", customer.email)
          if (customer.phone.isNotBlank()) ProfileField("Phone", customer.phone)
          if (customer.city.isNotBlank()) ProfileField("City", customer.city)
        } else {
          Text(
            text = "Customer details will appear once account data is loaded.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )
        }
      }
    }

    Spacer(modifier = Modifier.weight(1f))

    OutlinedButton(
      onClick = onLogoutClick,
      colors = ButtonDefaults.outlinedButtonColors(
        contentColor = MaterialTheme.colorScheme.error
      ),
      modifier = Modifier
        .fillMaxWidth()
        .height(48.dp)
    ) {
      Text("Log Out")
    }
  }
}

@Composable
private fun ProfileField(label: String, value: String) {
  Column {
    Text(
      text = label,
      style = MaterialTheme.typography.labelMedium,
      color = MaterialTheme.colorScheme.onSurfaceVariant
    )
    Text(
      text = value,
      style = MaterialTheme.typography.bodyLarge,
      fontWeight = FontWeight.Medium
    )
  }
}