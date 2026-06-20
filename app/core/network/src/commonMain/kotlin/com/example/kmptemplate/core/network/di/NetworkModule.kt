package com.example.kmptemplate.core.network.di

import com.example.kmptemplate.core.network.KtorSampleApi
import com.example.kmptemplate.core.network.SampleApi
import com.example.kmptemplate.core.network.createAppHttpClient
import org.koin.dsl.module

val networkModule = module {
    single { createAppHttpClient() }
    single<SampleApi> { KtorSampleApi(get()) }
}
