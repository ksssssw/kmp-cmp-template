package com.example.kmptemplate.core.data.repository

import com.example.kmptemplate.core.model.Item
import kotlinx.coroutines.flow.Flow

enum class SyncResult {
    SYNCED,
    SKIPPED_FRESH,
    FAILED_WITH_CACHE,   // 갱신 실패했지만 기존 캐시로 동작 가능
    FAILED_NO_CACHE,     // 캐시도 없음 → UI는 빈 상태 안내
}

/**
 * offline-first 샘플 리포지토리 계약.
 *
 * - [observeItems] 는 항상 로컬 DB(단일 진실 공급원)를 관찰한다.
 * - [syncIfStale] 는 TTL 만료 시에만 원격에서 가져와 DB를 갱신한다.
 */
interface ItemRepository {

    fun observeItems(): Flow<List<Item>>

    /** TTL 만료 시에만 원격 갱신. 캐시가 신선하면 스킵. */
    suspend fun syncIfStale(force: Boolean = false): SyncResult

    suspend fun isCacheAvailable(): Boolean
}
