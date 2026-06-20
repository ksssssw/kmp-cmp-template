package com.example.kmptemplate.di

import com.example.kmptemplate.core.data.di.appCoreModules
import com.example.kmptemplate.core.data.sync.DataSyncInitializer
import com.example.kmptemplate.feature.list.impl.listModule
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration
import org.koin.mp.KoinPlatform

/**
 * Android/iOS 공통 Koin 초기화 진입점.
 * 초기화 직후 원격 데이터를 백그라운드 동기화한다 (TTL 만료 시에만 네트워크 요청).
 *
 * feature 모듈 ViewModel 추가 시 [featureModules] 목록에 각 feature의 Koin 모듈을 더한다.
 */
fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        modules(appCoreModules() + featureModules())
    }
    KoinPlatform.getKoin().get<DataSyncInitializer>().initialize()
}

/** feature ViewModel Koin 모듈. 새 feature 추가 시 여기에 등록한다. */
private fun featureModules() = listOf(
    listModule,
)
