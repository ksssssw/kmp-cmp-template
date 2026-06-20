package com.example.kmptemplate.core.model

/**
 * 샘플 도메인 모델.
 *
 * 이 템플릿의 offline-first 흐름(network → DB 캐시 → repository → ViewModel)을 보여주기 위한
 * 최소 모델이다. 실제 앱에서는 이 파일을 도메인 모델로 교체한다.
 */
data class Item(
    val id: String,
    val title: String,
    val body: String,
    val tags: List<String> = emptyList(),
)
