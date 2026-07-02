package com.selectpizza.data.remote

import com.selectpizza.data.remote.dto.PizzasResponseDto
import retrofit2.http.GET

interface PizzaApi {
    @GET("api/pizzas")
    suspend fun getPizzas(): PizzasResponseDto
}
