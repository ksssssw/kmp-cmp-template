package com.example.kmptemplate.navigation

import androidx.navigation3.runtime.NavKey
import com.example.kmptemplate.feature.home.api.HomeRoute
import com.example.kmptemplate.feature.list.api.ListRoute
import com.example.kmptemplate.feature.settings.api.SettingsRoute

enum class TopLevelDestination(val icon: String, val label: String, val route: NavKey) {
    HOME("🏠", "Home", HomeRoute),
    LIST("📋", "List", ListRoute),
    SETTINGS("⚙️", "Settings", SettingsRoute),
}
