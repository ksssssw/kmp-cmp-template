package com.example.kmptemplate.core.data.repository

import com.example.kmptemplate.core.common.time.TimeProvider
import com.example.kmptemplate.core.database.dao.ItemDao
import com.example.kmptemplate.core.database.dao.SyncMetadataDao
import com.example.kmptemplate.core.database.entity.ItemEntity
import com.example.kmptemplate.core.database.entity.SyncMetadataEntity
import com.example.kmptemplate.core.network.ItemDto
import com.example.kmptemplate.core.network.SampleApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

class DefaultItemRepositoryTest {

    private val api = FakeSampleApi()
    private val itemDao = FakeItemDao()
    private val syncMetadataDao = FakeSyncMetadataDao()
    private var now = 1_000L
    private val repository = DefaultItemRepository(
        api = api,
        itemDao = itemDao,
        syncMetadataDao = syncMetadataDao,
        timeProvider = TimeProvider { now },
    )

    @Test
    fun firstSync_fetchesAndCaches() = runTest {
        api.items = listOf(ItemDto(1, "t", "b"))

        val result = repository.syncIfStale()

        assertEquals(SyncResult.SYNCED, result)
        assertEquals(1, itemDao.count())
        assertEquals(1, api.callCount)
    }

    @Test
    fun secondSyncWithinTtl_isSkipped() = runTest {
        api.items = listOf(ItemDto(1, "t", "b"))
        repository.syncIfStale()

        val result = repository.syncIfStale()

        assertEquals(SyncResult.SKIPPED_FRESH, result)
        assertEquals(1, api.callCount)   // 추가 네트워크 요청 없음
    }

    @Test
    fun afterTtl_refetches() = runTest {
        api.items = listOf(ItemDto(1, "t", "b"))
        repository.syncIfStale()

        now += 2L * 60 * 60 * 1000   // TTL(1h) 경과
        val result = repository.syncIfStale()

        assertEquals(SyncResult.SYNCED, result)
        assertEquals(2, api.callCount)
    }

    @Test
    fun apiFailureWithCache_returnsFailedWithCache() = runTest {
        api.items = listOf(ItemDto(1, "t", "b"))
        repository.syncIfStale()
        now += 2L * 60 * 60 * 1000
        api.shouldThrow = true

        assertEquals(SyncResult.FAILED_WITH_CACHE, repository.syncIfStale())
    }

    @Test
    fun apiFailureNoCache_returnsFailedNoCache() = runTest {
        api.shouldThrow = true

        assertEquals(SyncResult.FAILED_NO_CACHE, repository.syncIfStale())
    }
}

private class FakeSampleApi : SampleApi {
    var items: List<ItemDto> = emptyList()
    var shouldThrow = false
    var callCount = 0

    override suspend fun getItems(): List<ItemDto> {
        callCount++
        if (shouldThrow) error("network down")
        return items
    }
}

private class FakeItemDao : ItemDao {
    private val items = MutableStateFlow<List<ItemEntity>>(emptyList())

    override fun observeAll(): Flow<List<ItemEntity>> = items
    override suspend fun findById(id: String): ItemEntity? = items.value.find { it.id == id }
    override suspend fun count(): Int = items.value.size
    override suspend fun upsertAll(items: List<ItemEntity>) {
        this.items.value = this.items.value + items
    }
    override suspend fun clear() {
        items.value = emptyList()
    }
}

private class FakeSyncMetadataDao : SyncMetadataDao {
    private val store = mutableMapOf<String, SyncMetadataEntity>()
    override suspend fun get(key: String): SyncMetadataEntity? = store[key]
    override suspend fun upsert(metadata: SyncMetadataEntity) {
        store[metadata.key] = metadata
    }
}
