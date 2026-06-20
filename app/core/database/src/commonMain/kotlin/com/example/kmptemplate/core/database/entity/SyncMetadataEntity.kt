package com.example.kmptemplate.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/** 카탈로그 교체와 한 트랜잭션으로 갱신되는 동기화 시각 기록 (DataStore가 아닌 Room에 두는 이유). */
@Entity(tableName = "sync_metadata")
data class SyncMetadataEntity(
    @PrimaryKey val key: String,
    val lastSyncedAt: Long,
)
