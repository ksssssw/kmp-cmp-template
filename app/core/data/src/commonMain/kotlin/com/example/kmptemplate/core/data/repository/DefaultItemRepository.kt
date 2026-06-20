package com.example.kmptemplate.core.data.repository

import com.example.kmptemplate.core.common.time.TimeProvider
import com.example.kmptemplate.core.data.mapper.toDomain
import com.example.kmptemplate.core.data.mapper.toEntity
import com.example.kmptemplate.core.database.dao.ItemDao
import com.example.kmptemplate.core.database.dao.SyncMetadataDao
import com.example.kmptemplate.core.database.entity.SyncMetadataEntity
import com.example.kmptemplate.core.model.Item
import com.example.kmptemplate.core.network.SampleApi
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class DefaultItemRepository(
    private val api: SampleApi,
    private val itemDao: ItemDao,
    private val syncMetadataDao: SyncMetadataDao,
    private val timeProvider: TimeProvider,
) : ItemRepository {

    override fun observeItems(): Flow<List<Item>> =
        itemDao.observeAll().map { entities -> entities.map { it.toDomain() } }

    override suspend fun syncIfStale(force: Boolean): SyncResult {
        val lastSyncedAt = syncMetadataDao.get(KEY_ITEMS_SYNC)?.lastSyncedAt ?: 0L
        val isFresh = timeProvider.nowEpochMillis() - lastSyncedAt < TTL_MILLIS
        if (!force && isFresh && itemDao.count() > 0) {
            return SyncResult.SKIPPED_FRESH
        }

        return try {
            val now = timeProvider.nowEpochMillis()
            val items = api.getItems().map { it.toEntity(cachedAt = now) }
            itemDao.replaceAll(items)
            syncMetadataDao.upsert(SyncMetadataEntity(key = KEY_ITEMS_SYNC, lastSyncedAt = now))
            SyncResult.SYNCED
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (itemDao.count() > 0) SyncResult.FAILED_WITH_CACHE else SyncResult.FAILED_NO_CACHE
        }
    }

    override suspend fun isCacheAvailable(): Boolean = itemDao.count() > 0

    private companion object {
        const val KEY_ITEMS_SYNC = "items"
        const val TTL_MILLIS = 60L * 60 * 1000   // 1시간
    }
}
