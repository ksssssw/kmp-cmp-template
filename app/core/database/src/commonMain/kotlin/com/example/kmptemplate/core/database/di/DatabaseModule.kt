package com.example.kmptemplate.core.database.di

import com.example.kmptemplate.core.database.AppDatabase
import com.example.kmptemplate.core.database.createAppDatabase
import org.koin.core.module.Module
import org.koin.dsl.module

/** 플랫폼별 RoomDatabase.Builder<AppDatabase> 제공 (Android: Context 필요 / iOS: 파일 경로). */
expect val databasePlatformModule: Module

val databaseModule = module {
    includes(databasePlatformModule)
    single { createAppDatabase(get()) }
    single { get<AppDatabase>().itemDao() }
    single { get<AppDatabase>().syncMetadataDao() }
}
