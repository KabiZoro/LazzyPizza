package com.kabi.lazzypizza.home.di

import com.kabi.lazzypizza.home.data.FirebaseProductDataSource
import com.kabi.lazzypizza.home.domain.ProductDataSource
import org.koin.dsl.module

val homeModule = module {
    single<ProductDataSource> { FirebaseProductDataSource }
}