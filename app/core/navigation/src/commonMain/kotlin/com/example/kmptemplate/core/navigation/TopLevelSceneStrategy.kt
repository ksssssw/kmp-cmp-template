package com.example.kmptemplate.core.navigation

import androidx.compose.animation.core.snap
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.systemBars
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.scene.Scene
import androidx.navigation3.scene.SceneStrategy
import androidx.navigation3.scene.SceneStrategyScope
import androidx.navigation3.ui.NavDisplay

class TopLevelNavScene<T : Any>(
    private val entry: NavEntry<T>,
    override val previousEntries: List<NavEntry<T>>,
    private val bottomNavigationContent: @Composable () -> Unit,
) : Scene<T> {
    override val key: Any = entry.contentKey
    override val entries: List<NavEntry<T>> = listOf(entry)

    override val content: @Composable (() -> Unit) = {
        Column(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    // 아래 NavigationBar가 bottom 인셋을 이미 차지하므로, 화면 레벨
                    // windowInsetsPadding(Vertical)이 bottom을 이중 적용하지 않도록 소비한다.
                    .consumeWindowInsets(WindowInsets.systemBars.only(WindowInsetsSides.Bottom))
            ) {
                entry.Content()
            }
            bottomNavigationContent()
        }
    }

    companion object Companion {
        internal const val TOP_LEVEL_DESTINATION = "top_level_destination"

        // 탭 전환은 iOS 네이티브처럼 즉시 전환 — push/pop 모두 snap.
        // predictive back은 제스처가 진행도를 시킹하므로 snap이면 멈춰 보임 → 짧은 fade.
        fun topLevelScene(): Map<String, Any> =
            mapOf(TOP_LEVEL_DESTINATION to true) +
                NavDisplay.transitionSpec {
                    fadeIn(snap()) togetherWith fadeOut(snap())
                } +
                NavDisplay.popTransitionSpec {
                    fadeIn(snap()) togetherWith fadeOut(snap())
                } +
                NavDisplay.predictivePopTransitionSpec { _ ->
                    fadeIn(tween(150)) togetherWith fadeOut(tween(150))
                }
    }
}

class TopLevelSceneStrategy<T : Any>(
    private val bottomNavigationContent: @Composable () -> Unit,
) : SceneStrategy<T> {
    override fun SceneStrategyScope<T>.calculateScene(entries: List<NavEntry<T>>): Scene<T>? {
        val lastEntry = entries.lastOrNull() ?: return null

        if (!lastEntry.metadata.containsKey(TopLevelNavScene.TOP_LEVEL_DESTINATION)) return null

        return TopLevelNavScene(
            entry = lastEntry,
            previousEntries = entries.dropLast(1),
            bottomNavigationContent = bottomNavigationContent,
        )
    }
}

@Composable
fun <T : Any> rememberTopLevelSceneStrategy(
    bottomNavigationContent: @Composable () -> Unit,
): TopLevelSceneStrategy<T> {
    return remember {
        TopLevelSceneStrategy(
            bottomNavigationContent = bottomNavigationContent
        )
    }
}