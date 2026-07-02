package com.selectpizza.presentation.catalog

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.selectpizza.domain.model.PizzaSize
import com.selectpizza.domain.usecase.GetPizzasUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CatalogViewModel(
    getPizzas: GetPizzasUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(CatalogUiState())
    val state: StateFlow<CatalogUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            getPizzas().collect { pizzas ->
                _state.update { it.copy(pizzas = pizzas) }
            }
        }
    }

    fun onPageChanged(index: Int) {
        _state.update { it.copy(selectedIndex = index.coerceIn(0, (it.pizzas.size - 1).coerceAtLeast(0))) }
    }

    fun onSizeSelected(size: PizzaSize) {
        val pizza = _state.value.current ?: return
        _state.update { it.copy(sizes = it.sizes + (pizza.id to size)) }
    }

    fun increaseQty() {
        val pizza = _state.value.current ?: return
        val next = _state.value.currentQty + 1
        _state.update { it.copy(quantities = it.quantities + (pizza.id to next)) }
    }

    fun decreaseQty() {
        val pizza = _state.value.current ?: return
        val next = (_state.value.currentQty - 1).coerceAtLeast(1)
        _state.update { it.copy(quantities = it.quantities + (pizza.id to next)) }
    }

    class Factory(
        private val getPizzas: GetPizzasUseCase,
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T =
            CatalogViewModel(getPizzas) as T
    }
}
