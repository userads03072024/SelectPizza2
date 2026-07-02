package com.selectpizza.domain.usecase

import com.selectpizza.domain.model.Pizza
import com.selectpizza.domain.repository.PizzaRepository
import kotlinx.coroutines.flow.Flow

class GetPizzasUseCase(
    private val repository: PizzaRepository,
) {
    operator fun invoke(): Flow<List<Pizza>> = repository.observePizzas()
}

class RefreshPizzasUseCase(
    private val repository: PizzaRepository,
) {
    suspend operator fun invoke() = repository.refreshPizzas()
}
