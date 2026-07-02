package com.selectpizza.data.local.entity

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Relation

@Entity(tableName = "pizzas")
data class PizzaEntity(
    @PrimaryKey val id: String,
    val name: String,
    val description: String,
    val imageUrl: String,
    val defaultSize: String,
)

@Entity(
    tableName = "variants",
    primaryKeys = ["pizzaId", "size"],
)
data class VariantEntity(
    val pizzaId: String,
    val size: String,
    val price: Double,
)

data class PizzaWithVariants(
    @Embedded val pizza: PizzaEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "pizzaId",
    )
    val variants: List<VariantEntity>,
)
