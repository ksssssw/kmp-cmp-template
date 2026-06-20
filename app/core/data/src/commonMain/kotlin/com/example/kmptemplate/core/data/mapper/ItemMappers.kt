package com.example.kmptemplate.core.data.mapper

import com.example.kmptemplate.core.database.entity.ItemEntity
import com.example.kmptemplate.core.model.Item
import com.example.kmptemplate.core.network.ItemDto

fun ItemDto.toEntity(cachedAt: Long): ItemEntity =
    ItemEntity(
        id = id.toString(),
        title = title,
        body = body,
        tags = emptyList(),
        cachedAt = cachedAt,
    )

fun ItemEntity.toDomain(): Item =
    Item(
        id = id,
        title = title,
        body = body,
        tags = tags,
    )
