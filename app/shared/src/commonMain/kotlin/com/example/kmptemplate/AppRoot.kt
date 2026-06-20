package com.example.kmptemplate

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.example.kmptemplate.navigation.TopLevelDestination
import com.example.kmptemplate.navigation.appNavSavedStateConfig
import com.example.kmptemplate.core.navigation.NavigationState
import com.example.kmptemplate.core.navigation.Navigator
import com.example.kmptemplate.core.navigation.iosPopTransitionSpec
import com.example.kmptemplate.core.navigation.iosPredictivePopTransitionSpec
import com.example.kmptemplate.core.navigation.iosPushTransitionSpec
import com.example.kmptemplate.core.navigation.rememberNavigationState
import com.example.kmptemplate.core.navigation.rememberTopLevelSceneStrategy
import com.example.kmptemplate.core.navigation.toEntries
import com.example.kmptemplate.core.ui.theme.AppTheme
import com.example.kmptemplate.feature.detail.impl.detailEntryBuilder
import com.example.kmptemplate.feature.home.api.HomeRoute
import com.example.kmptemplate.feature.home.impl.homeEntryBuilder
import com.example.kmptemplate.feature.list.impl.listEntryBuilder
import com.example.kmptemplate.feature.settings.impl.settingsEntryBuilder

@Composable
fun AppRoot() {
    val navState = rememberNavigationState(
        startKey = HomeRoute,
        topLevelKeys = TopLevelDestination.entries.map { it.route }.toSet(),
        savedStateConfig = appNavSavedStateConfig,
    )
    val navigator = remember(navState) { Navigator(navState) }

    val topLevelNavSceneStrategy = rememberTopLevelSceneStrategy<NavKey>(
        bottomNavigationContent = {
            BottomNavBar(navState, navigator)
        }
    )
    val entryProvider = entryProvider {
        homeEntryBuilder(navigator)
        listEntryBuilder(navigator)
        detailEntryBuilder()
        settingsEntryBuilder()
    }

    AppTheme {
        Scaffold(
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
        ) { innerPadding ->
            Box(
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .consumeWindowInsets(innerPadding)
                    .windowInsetsPadding(
                        WindowInsets.safeDrawing.only(
                            WindowInsetsSides.Horizontal
                        )
                    )
            ) {
                // 모든 entry에 불투명 배경 보장 — 슬라이드 전환 시 텍스트/배경 분리 아티팩트 방지
                val backgroundDecorator = remember {
                    NavEntryDecorator<NavKey> { entry ->
                        Surface(
                            modifier = Modifier.fillMaxSize(),
                            color = MaterialTheme.colorScheme.background,
                        ) {
                            entry.Content()
                        }
                    }
                }
                val entries = navState.toEntries(
                    entryProvider = entryProvider,
                    extraDecorators = listOf(backgroundDecorator),
                )
                NavDisplay(
                    entries = entries,
                    onBack = { navigator.goBack() },
                    // 상세 push/pop은 양 플랫폼 동일한 iOS 스타일 슬라이드.
                    // 탭 전환은 topLevelScene() 메타데이터가 즉시 전환으로 오버라이드.
                    transitionSpec = iosPushTransitionSpec(),
                    popTransitionSpec = iosPopTransitionSpec(),
                    predictivePopTransitionSpec = iosPredictivePopTransitionSpec(),
                    sceneStrategies = listOf(topLevelNavSceneStrategy),
                )
            }
        }
    }
}

@Composable
private fun BottomNavBar(state: NavigationState, navigator: Navigator) {
    NavigationBar {
        TopLevelDestination.entries.forEach { dest ->
            NavigationBarItem(
                selected = state.currentTopLevelKey == dest.route,
                onClick = { navigator.navigate(dest.route) },
                icon = { Text(dest.icon) },
                label = { Text(dest.label) },
            )
        }
    }
}
