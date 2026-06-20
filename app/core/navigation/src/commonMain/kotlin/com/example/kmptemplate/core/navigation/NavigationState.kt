package com.example.kmptemplate.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.toMutableStateList
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberDecoratedNavEntries
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.savedstate.serialization.SavedStateConfiguration

class NavigationState(
    val startKey: NavKey,
    val topLevelStack: NavBackStack<NavKey>,
    val subStacks: Map<NavKey, NavBackStack<NavKey>>,
) {
    val currentTopLevelKey: NavKey by derivedStateOf { topLevelStack.last() }
    val topLevelKeys: Set<NavKey> get() = subStacks.keys
    val currentSubStack: NavBackStack<NavKey>
        get() = subStacks[currentTopLevelKey]
            ?: error("Sub stack for $currentTopLevelKey does not exist")
    val currentKey: NavKey by derivedStateOf { currentSubStack.last() }
}

@Composable
fun rememberNavigationState(
    startKey: NavKey,
    topLevelKeys: Set<NavKey>,
    savedStateConfig: SavedStateConfiguration = SavedStateConfiguration.DEFAULT,
): NavigationState {
    val topLevelStack = rememberNavBackStack(savedStateConfig, startKey)
    val subStacks = topLevelKeys.associateWith { key ->
        rememberNavBackStack(savedStateConfig, key)
    }
    return remember(startKey, topLevelKeys) {
        NavigationState(startKey, topLevelStack, subStacks)
    }
}

// 방문한 모든 탭의 NavEntry를 평면화. 탭 전환 시에도 각 탭의 Composable 상태가 보존된다.
@Composable
fun NavigationState.toEntries(
    entryProvider: (NavKey) -> NavEntry<NavKey>,
    extraDecorators: List<NavEntryDecorator<NavKey>> = emptyList(),
): SnapshotStateList<NavEntry<NavKey>> {
    val decoratedEntries = subStacks.mapValues { (_, stack) ->
        rememberDecoratedNavEntries(
            backStack = stack,
            entryDecorators = listOf(rememberSaveableStateHolderNavEntryDecorator<NavKey>()) + extraDecorators,
            entryProvider = entryProvider,
        )
    }
    return topLevelStack
        .flatMap { key -> decoratedEntries[key] ?: emptyList() }
        .toMutableStateList()
}
