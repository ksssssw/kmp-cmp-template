package com.example.kmptemplate.core.data.di

import com.example.kmptemplate.core.common.di.ApplicationScopeQualifier
import com.example.kmptemplate.core.common.di.commonModule
import com.example.kmptemplate.core.data.repository.DefaultItemRepository
import com.example.kmptemplate.core.data.repository.ItemRepository
import com.example.kmptemplate.core.data.sync.DataSyncInitializer
import com.example.kmptemplate.core.database.di.databaseModule
import com.example.kmptemplate.core.network.di.networkModule
import org.koin.core.module.Module
import org.koin.dsl.module

val dataModule = module {
    single<ItemRepository> { DefaultItemRepository(get(), get(), get(), get()) }
    single { DataSyncInitializer(get(), get(ApplicationScopeQualifier)) }
}

/** 앱 진입점(Android Application / iOS initKoin)이 등록하는 core 레이어 전체 모듈. */
fun appCoreModules(): List<Module> =
    listOf(commonModule, databaseModule, networkModule, dataModule)
