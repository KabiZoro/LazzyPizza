package com.kabi.lazzypizza.app.di

import com.kabi.lazzypizza.app.LazzyPizzaApplication
import kotlinx.coroutines.CoroutineScope
import org.koin.android.ext.koin.androidApplication
import org.koin.dsl.module

val appModule = module {
    single<CoroutineScope> {
        (androidApplication() as LazzyPizzaApplication).applicationScope
    }
}