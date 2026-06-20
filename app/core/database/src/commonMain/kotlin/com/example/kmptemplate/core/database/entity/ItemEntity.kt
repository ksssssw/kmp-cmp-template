package com.example.kmptemplate.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "item")
data class ItemEntity(
    @PrimaryKey val id: String,
    val title: String,
    val body: String,
    val tags: List<String>,   // StringListConverter로 직렬화
    val cachedAt: Long,
)
