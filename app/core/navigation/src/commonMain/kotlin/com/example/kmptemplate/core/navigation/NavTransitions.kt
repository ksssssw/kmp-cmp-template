package com.example.kmptemplate.core.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection
import androidx.compose.animation.ContentTransform
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.togetherWith
import androidx.navigation3.scene.Scene

private const val NAV_TRANSITION_MILLIS = 350

// 들어오는 화면이 전체 폭을 이동하는 동안 나가는 화면은 1/3만 이동 (iOS 패럴랙스)
private const val PARALLAX_DIVISOR = 3

private val NavEasing = CubicBezierEasing(0.25f, 0.1f, 0.25f, 1.0f)

fun <T : Any> iosPushTransitionSpec():
    AnimatedContentTransitionScope<Scene<T>>.() -> ContentTransform = {
    slideIntoContainer(
        towards = SlideDirection.Left,
        animationSpec = tween(NAV_TRANSITION_MILLIS, easing = NavEasing),
    ) togetherWith slideOutOfContainer(
        towards = SlideDirection.Left,
        animationSpec = tween(NAV_TRANSITION_MILLIS, easing = NavEasing),
        targetOffset = { it / PARALLAX_DIVISOR },
    )
}

fun <T : Any> iosPopTransitionSpec():
    AnimatedContentTransitionScope<Scene<T>>.() -> ContentTransform = {
    slideIntoContainer(
        towards = SlideDirection.Right,
        animationSpec = tween(NAV_TRANSITION_MILLIS, easing = NavEasing),
        initialOffset = { it / PARALLAX_DIVISOR },
    ) togetherWith slideOutOfContainer(
        towards = SlideDirection.Right,
        animationSpec = tween(NAV_TRANSITION_MILLIS, easing = NavEasing),
    )
}

// 제스처가 진행도를 시킹하므로 LinearEasing으로 손가락을 1:1 추적한다.
// swipe edge 파라미터는 무시 (항상 Right — androidx.navigationevent 직접 의존 회피)
fun <T : Any> iosPredictivePopTransitionSpec():
    AnimatedContentTransitionScope<Scene<T>>.(Int) -> ContentTransform = { _ ->
    slideIntoContainer(
        towards = SlideDirection.Right,
        animationSpec = tween(NAV_TRANSITION_MILLIS, easing = LinearEasing),
        initialOffset = { it / PARALLAX_DIVISOR },
    ) togetherWith slideOutOfContainer(
        towards = SlideDirection.Right,
        animationSpec = tween(NAV_TRANSITION_MILLIS, easing = LinearEasing),
    )
}
