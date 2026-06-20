package com.example.kmptemplate.core.common.di

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import org.koin.core.module.Module
import org.koin.core.qualifier.named
import org.koin.dsl.module
import com.example.kmptemplate.core.common.coroutines.AppDispatchers
import com.example.kmptemplate.core.common.datastore.AppPreferences
import com.example.kmptemplate.core.common.time.SystemTimeProvider

/** 앱 전체 수명의 CoroutineScope qualifier (백그라운드 동기화 등). */
val ApplicationScopeQualifier = named("ApplicationScope")

/** 플랫폼별 DataStore<Preferences> 제공 (Android: filesDir / iOS: NSDocumentDirectory). */
expect val commonPlatformModule: Module

val commonModule = module {
    includes(commonPlatformModule)
    single { AppDispatchers() }
    single(ApplicationScopeQualifier) {
        CoroutineScope(SupervisorJob() + get<AppDispatchers>().default)
    }
    single { SystemTimeProvider }
    single { AppPreferences(get()) }
}
