package com.kabi.lazzypizza.app

import android.app.Application
import com.kabi.lazzypizza.app.di.appModule
import com.kabi.lazzypizza.home.di.homeModule
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class LazzyPizzaApplication: Application() {

    val applicationScope = CoroutineScope(Dispatchers.Default + SupervisorJob())

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@LazzyPizzaApplication)
            modules(homeModule, appModule)
        }
    }
}