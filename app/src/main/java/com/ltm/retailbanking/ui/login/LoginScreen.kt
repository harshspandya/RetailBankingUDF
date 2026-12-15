package com.ltm.retailbanking.ui.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun LoginRoute(
  onLoginSuccess: () -> Unit,
  viewModel: LoginViewModel = hiltViewModel()
) {
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()

  LaunchedEffect(Unit) {
    viewModel.loginSuccessEvent.collect {
      onLoginSuccess()
    }
  }

  LoginScreen(
    uiState = uiState,
    onUsernameChanged = viewModel::onUsernameChanged,
    onPasswordChanged = viewModel::onPasswordChanged,
    onTogglePasswordVisibility = viewModel::onTogglePasswordVisibility,
    onLoginClick = viewModel::onLoginClick
  )
}

@Composable
fun LoginScreen(
  uiState: LoginUiState,
  onUsernameChanged: (String) -> Unit,
  onPasswordChanged: (String) -> Unit,
  onTogglePasswordVisibility: () -> Unit,
  onLoginClick: () -> Unit
) {
  Scaffold { innerPadding ->
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding)
        .padding(horizontal = 24.dp)
        .verticalScroll(rememberScrollState())
        .imePadding(),
      verticalArrangement = Arrangement.Center,
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      Icon(
        imageVector = Icons.Filled.AccountBalance,
        contentDescription = "Sterling Crest Bank icon",
        tint = MaterialTheme.colorScheme.primary,
        modifier = Modifier.size(56.dp)
      )
      Spacer(modifier = Modifier.height(12.dp))
      Text(
        text = "Welcome Back",
        style = MaterialTheme.typography.headlineMedium,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.semantics { heading() }
      )
      Text(
        text = "Sign in to access your retail accounts",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant
      )

      Spacer(modifier = Modifier.height(28.dp))

      OutlinedTextField(
        value = uiState.username,
        onValueChange = onUsernameChanged,
        label = { Text("Username") },
        singleLine = true,
        isError = uiState.usernameError != null,
        supportingText = uiState.usernameError?.let { error -> { Text(error) } },
        keyboardOptions = KeyboardOptions(
          keyboardType = KeyboardType.Text,
          imeAction = ImeAction.Next
        ),
        modifier = Modifier
          .fillMaxWidth()
          .testTag("username_field")
      )

      Spacer(modifier = Modifier.height(12.dp))

      OutlinedTextField(
        value = uiState.password,
        onValueChange = onPasswordChanged,
        label = { Text("Password") },
        singleLine = true,
        isError = uiState.passwordError != null,
        supportingText = uiState.passwordError?.let { error -> { Text(error) } },
        visualTransformation = if (uiState.isPasswordVisible) {
          VisualTransformation.None
        } else {
          PasswordVisualTransformation()
        },
        trailingIcon = {
          IconButton(onClick = onTogglePasswordVisibility) {
            Icon(
              imageVector = if (uiState.isPasswordVisible) {
                Icons.Filled.VisibilityOff
              } else {
                Icons.Filled.Visibility
              },
              contentDescription = if (uiState.isPasswordVisible) {
                "Hide password"
              } else {
                "Show password"
              }
            )
          }
        },
        keyboardOptions = KeyboardOptions(
          keyboardType = KeyboardType.Password,
          imeAction = ImeAction.Done
        ),
        keyboardActions = KeyboardActions(onDone = { onLoginClick() }),
        modifier = Modifier
          .fillMaxWidth()
          .testTag("password_field")
      )

      if (uiState.generalError != null) {
        Spacer(modifier = Modifier.height(8.dp))
        Text(
          text = uiState.generalError,
          color = MaterialTheme.colorScheme.error,
          style = MaterialTheme.typography.bodySmall,
          modifier = Modifier
            .fillMaxWidth()
            .testTag("general_error_text")
        )
      }

      Spacer(modifier = Modifier.height(24.dp))

      Button(
        onClick = onLoginClick,
        modifier = Modifier
          .fillMaxWidth()
          .height(50.dp)
          .testTag("login_button")
      ) {
        Text("Log In")
      }

      Spacer(modifier = Modifier.height(20.dp))

      Card(
        colors = CardDefaults.cardColors(
          containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
        ),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(modifier = Modifier.padding(12.dp)) {
          Text(
            text = "Demo Credentials",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold
          )
          Text(
            text = "Username: testuser  |  Password: Password123",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )
        }
      }
    }
  }
}