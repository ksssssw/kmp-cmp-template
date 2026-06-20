package com.example.kmptemplate.feature.list.impl

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.example.kmptemplate.core.navigation.Navigator
import com.example.kmptemplate.core.navigation.TopLevelNavScene.Companion.topLevelScene
import com.example.kmptemplate.feature.detail.api.navigateToDetail
import com.example.kmptemplate.feature.list.api.ListRoute

fun EntryProviderScope<NavKey>.listEntryBuilder(navigator: Navigator) {
    entry<ListRoute>(
        metadata = topLevelScene()
    ) {
        ListScreen(onItemClick = navigator::navigateToDetail)
    }
}
