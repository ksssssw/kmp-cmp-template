package com.example.kmptemplate.core.network

import kotlinx.serialization.Serializable

/**
 * 샘플 원격 API. 공개 테스트 엔드포인트(jsonplaceholder)를 사용한다.
 *
 * 실패 시 예외를 던진다 — offline-first 경계인 Repository(core:data)에서 처리한다.
 * 실제 앱에서는 이 인터페이스/DTO를 도메인 API로 교체한다.
 */
interface SampleApi {
    suspend fun getItems(): List<ItemDto>
}

@Serializable
data class ItemDto(
    val id: Int,
    val title: String,
    val body: String,
)
