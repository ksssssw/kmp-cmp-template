package com.example.kmptemplate.feature.home.impl

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.example.kmptemplate.core.navigation.Navigator
import com.example.kmptemplate.core.navigation.TopLevelNavScene.Companion.topLevelScene
import com.example.kmptemplate.feature.home.api.HomeRoute
import com.example.kmptemplate.feature.settings.api.navigateToSettings

fun EntryProviderScope<NavKey>.homeEntryBuilder(navigator: Navigator) {
    entry<HomeRoute>(
        metadata = topLevelScene()
    ) {
        HomeScreen(onSettingsClick = navigator::navigateToSettings)
    }
}
