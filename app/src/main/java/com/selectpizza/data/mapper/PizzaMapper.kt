package com.selectpizza.data.mapper

import com.selectpizza.data.local.entity.PizzaEntity
import com.selectpizza.data.local.entity.PizzaWithVariants
import com.selectpizza.data.local.entity.VariantEntity
import com.selectpizza.data.remote.dto.PizzaDto
import com.selectpizza.domain.model.Pizza
import com.selectpizza.domain.model.PizzaSize
import com.selectpizza.domain.model.PizzaVariant

fun PizzaDto.toEntity(): PizzaEntity =
    PizzaEntity(
        id = id,
        name = name,
        description = description,
        imageUrl = imageUrl,
        defaultSize = defaultSize,
    )

fun PizzaDto.toVariantEntities(): List<VariantEntity> =
    variants.map { variant ->
        VariantEntity(
            pizzaId = id,
            size = variant.size,
            price = variant.price,
        )
    }

fun PizzaWithVariants.toDomain(): Pizza =
    Pizza(
        id = pizza.id,
        name = pizza.name,
        description = pizza.description,
        imageUrl = pizza.imageUrl,
        defaultSize = PizzaSize.from(pizza.defaultSize),
        variants = variants.map {
            PizzaVariant(
                size = PizzaSize.from(it.size),
                price = it.price,
            )
        },
    )

fun PizzaDto.toDomain(): Pizza =
    Pizza(
        id = id,
        name = name,
        description = description,
        imageUrl = imageUrl,
        defaultSize = PizzaSize.from(defaultSize),
        variants = variants.map {
            PizzaVariant(
                size = PizzaSize.from(it.size),
                price = it.price,
            )
        },
    )
