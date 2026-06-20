package com.example.kmptemplate.core.data.sync

import com.example.kmptemplate.core.data.repository.ItemRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

/**
 * 앱 시작 시 원격 데이터를 백그라운드로 갱신 (TTL 만료 시에만 실제 네트워크 요청).
 * fire-and-forget — 실패해도 캐시로 동작한다.
 */
class DataSyncInitializer(
    private val repository: ItemRepository,
    private val applicationScope: CoroutineScope,
) {
    fun initialize() {
        applicationScope.launch {
            repository.syncIfStale()
        }
    }
}
