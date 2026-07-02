package com.selectpizza.domain.repository

import com.selectpizza.domain.model.Pizza
import kotlinx.coroutines.flow.Flow

interface PizzaRepository {
    fun observePizzas(): Flow<List<Pizza>>
    suspend fun refreshPizzas()
}
