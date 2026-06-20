package com.example.kmptemplate.core.common.time

import kotlin.time.Clock
import kotlin.time.ExperimentalTime

/** 현재 시각 공급자. 캐시 TTL 등 시간 의존 로직의 테스트 가능성을 위해 주입한다. */
fun interface TimeProvider {
    fun nowEpochMillis(): Long
}

@OptIn(ExperimentalTime::class)
val SystemTimeProvider: TimeProvider = TimeProvider { Clock.System.now().toEpochMilliseconds() }
