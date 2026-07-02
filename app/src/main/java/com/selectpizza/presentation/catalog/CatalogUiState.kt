package com.selectpizza.presentation.catalog

import com.selectpizza.domain.model.Pizza
import com.selectpizza.domain.model.PizzaSize

data class CatalogUiState(
    val pizzas: List<Pizza> = emptyList(),
    val selectedIndex: Int = 0,
    val sizes: Map<String, PizzaSize> = emptyMap(),
    val quantities: Map<String, Int> = emptyMap(),
) {
    val current: Pizza? = pizzas.getOrNull(selectedIndex)

    val currentSize: PizzaSize
        get() = current?.let { sizes[it.id] ?: it.defaultSize } ?: PizzaSize.M

    val currentQty: Int
        get() = current?.let { quantities[it.id] ?: 1 } ?: 1

    val totalPrice: Double
        get() = current?.priceFor(currentSize)?.times(currentQty) ?: 0.0
}
