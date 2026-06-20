package com.example.kmptemplate.feature.settings.api

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable
import com.example.kmptemplate.core.navigation.Navigator

@Serializable
sealed interface SettingsNavKey : NavKey

@Serializable
data object SettingsRoute : SettingsNavKey

fun Navigator.navigateToSettings() = navigate(SettingsRoute)