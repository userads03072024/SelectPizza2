package com.selectpizza.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.selectpizza.data.local.entity.PizzaEntity
import com.selectpizza.data.local.entity.PizzaWithVariants
import com.selectpizza.data.local.entity.VariantEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PizzaDao {
    @Transaction
    @Query("SELECT * FROM pizzas ORDER BY name")
    fun observeAll(): Flow<List<PizzaWithVariants>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPizzas(items: List<PizzaEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVariants(items: List<VariantEntity>)

    @Query("DELETE FROM variants")
    suspend fun clearVariants()

    @Query("DELETE FROM pizzas")
    suspend fun clearPizzas()
}
