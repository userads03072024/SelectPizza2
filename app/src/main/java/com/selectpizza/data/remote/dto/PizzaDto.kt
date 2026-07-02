package com.selectpizza.data.remote.dto

import com.squareup.moshi.Json

data class PizzasResponseDto(
    @Json(name = "pizzas") val pizzas: List<PizzaDto>,
)

data class PizzaDto(
    @Json(name = "id") val id: String,
    @Json(name = "name") val name: String,
    @Json(name = "description") val description: String,
    @Json(name = "image_url") val imageUrl: String,
    @Json(name = "variants") val variants: List<VariantDto>,
    @Json(name = "default_size") val defaultSize: String,
)

data class VariantDto(
    @Json(name = "size") val size: String,
    @Json(name = "price") val price: Double,
)
