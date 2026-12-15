package com.ltm.retailbanking.ui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ltm.retailbanking.domain.model.LoginValidationResult
import com.ltm.retailbanking.domain.usecase.ValidateAndLoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
  private val validateAndLoginUseCase: ValidateAndLoginUseCase
) : ViewModel() {

  private val _uiState = MutableStateFlow(LoginUiState())
  val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

  private val _loginSuccessEvent = MutableSharedFlow<Unit>()
  val loginSuccessEvent: SharedFlow<Unit> = _loginSuccessEvent.asSharedFlow()

  fun onUsernameChanged(value: String) {
    _uiState.update {
      it.copy(username = value, usernameError = null, generalError = null)
    }
  }

  fun onPasswordChanged(value: String) {
    _uiState.update {
      it.copy(password = value, passwordError = null, generalError = null)
    }
  }

  fun onTogglePasswordVisibility() {
    _uiState.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
  }

  fun onLoginClick() {
    val current = _uiState.value
    when (val result = validateAndLoginUseCase(current.username, current.password)) {
      is LoginValidationResult.Success -> {
        // Clear sensitive input from UI state immediately
        _uiState.update { LoginUiState() }
        viewModelScope.launch {
          _loginSuccessEvent.emit(Unit)
        }
      }
      is LoginValidationResult.ValidationError -> {
        _uiState.update {
          it.copy(
            usernameError = result.usernameError,
            passwordError = result.passwordError,
            generalError = result.generalError
          )
        }
      }
    }
  }
}