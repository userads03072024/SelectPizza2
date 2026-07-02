package com.selectpizza.presentation.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.selectpizza.domain.usecase.GetPizzasUseCase
import com.selectpizza.domain.usecase.RefreshPizzasUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SplashViewModel(
    private val getPizzas: GetPizzasUseCase,
    private val refreshPizzas: RefreshPizzasUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(SplashUiState())
    val state: StateFlow<SplashUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            launch {
                try {
                    refreshPizzas()
                } catch (e: Exception) {
                    _state.update { it.copy(error = e.message ?: "Something went wrong") }
                }
            }

            getPizzas().collect { pizzas ->
                _state.update {
                    it.copy(
                        imageUrl = pizzas.firstOrNull()?.imageUrl,
                        dataReady = pizzas.isNotEmpty(),
                    )
                }
            }
        }
    }

    fun onSlicesFinished() {
        _state.update { it.copy(slicesFinished = true, panelVisible = true) }
    }

    fun onPanelShown() {
        _state.update { it.copy(phase = SplashPhase.WAIT) }
    }

    class Factory(
        private val getPizzas: GetPizzasUseCase,
        private val refreshPizzas: RefreshPizzasUseCase,
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T =
            SplashViewModel(getPizzas, refreshPizzas) as T
    }
}
