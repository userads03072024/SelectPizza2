package com.selectpizza.data.repository

import com.selectpizza.data.local.PizzaDao
import com.selectpizza.data.mapper.toDomain
import com.selectpizza.data.mapper.toEntity
import com.selectpizza.data.mapper.toVariantEntities
import com.selectpizza.data.remote.PizzaApi
import com.selectpizza.domain.model.Pizza
import com.selectpizza.domain.repository.PizzaRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PizzaRepositoryImpl(
    private val api: PizzaApi,
    private val dao: PizzaDao,
) : PizzaRepository {

    override fun observePizzas(): Flow<List<Pizza>> =
        dao.observeAll().map { rows -> rows.map { it.toDomain() } }

    override suspend fun refreshPizzas() {
        val remote = api.getPizzas().pizzas
        dao.clearVariants()
        dao.clearPizzas()
        dao.insertPizzas(remote.map { it.toEntity() })
        dao.insertVariants(remote.flatMap { it.toVariantEntities() })
    }
}
