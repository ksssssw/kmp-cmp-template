package com.example.kmptemplate.feature.settings.impl

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.example.kmptemplate.feature.settings.api.SettingsRoute

fun EntryProviderScope<NavKey>.settingsEntryBuilder() {
    entry<SettingsRoute> {
        SettingsScreen()
    }
}
