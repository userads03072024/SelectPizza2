package com.selectpizza.di

import com.selectpizza.data.local.PizzaDatabase
import com.selectpizza.data.remote.PizzaApi
import com.selectpizza.data.repository.PizzaRepositoryImpl
import com.selectpizza.domain.repository.PizzaRepository
import com.selectpizza.domain.usecase.GetPizzasUseCase
import com.selectpizza.domain.usecase.RefreshPizzasUseCase
import com.selectpizza.presentation.catalog.CatalogViewModel
import com.selectpizza.presentation.splash.SplashViewModel
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

class AppContainer(context: android.content.Context) {

    private val moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    private val api: PizzaApi = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(OkHttpClient.Builder().build())
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()
        .create(PizzaApi::class.java)

    private val database = PizzaDatabase.create(context)
    private val dao = database.pizzaDao()

    val repository: PizzaRepository = PizzaRepositoryImpl(api, dao)

    val getPizzas = GetPizzasUseCase(repository)
    val refreshPizzas = RefreshPizzasUseCase(repository)

    fun splashViewModelFactory() = SplashViewModel.Factory(getPizzas, refreshPizzas)
    fun catalogViewModelFactory() = CatalogViewModel.Factory(getPizzas)

    companion object {
        private const val BASE_URL = "https://oursongapp.com/"
    }
}
