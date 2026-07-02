package com.selectpizza

import android.app.Application
import com.selectpizza.di.AppContainer

class SelectPizzaApp : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
