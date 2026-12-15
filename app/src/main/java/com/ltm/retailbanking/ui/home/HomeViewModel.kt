package com.ltm.retailbanking.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ltm.retailbanking.domain.repository.AuthRepository
import com.ltm.retailbanking.domain.usecase.GetAccountSummaryUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
  private val getAccountSummaryUseCase: GetAccountSummaryUseCase,
  private val authRepository: AuthRepository
) : ViewModel() {

  private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
  val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

  init {
    loadAccountSummary()
  }

  fun loadAccountSummary(isRefresh: Boolean = false) {
    viewModelScope.launch {
      val currentState = _uiState.value
      if (isRefresh && currentState is HomeUiState.Success) {
        _uiState.value = currentState.copy(isRefreshing = true)
      } else {
        _uiState.value = HomeUiState.Loading
      }

      getAccountSummaryUseCase()
        .onSuccess { summary ->
          _uiState.value = HomeUiState.Success(
            summary = summary,
            isRefreshing = false
          )
        }
        .onFailure { throwable ->
          _uiState.value = HomeUiState.Error(
            message = throwable.message ?: "Failed to load account summary."
          )
        }
    }
  }

  fun logout() {
    authRepository.logout()
  }
}