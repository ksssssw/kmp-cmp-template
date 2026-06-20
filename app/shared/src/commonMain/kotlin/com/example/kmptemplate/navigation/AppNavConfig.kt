package com.example.kmptemplate.navigation

import androidx.navigation3.runtime.NavKey
import androidx.savedstate.serialization.SavedStateConfiguration
import com.example.kmptemplate.feature.detail.api.DetailRoute
import com.example.kmptemplate.feature.home.api.HomeRoute
import com.example.kmptemplate.feature.list.api.ListRoute
import com.example.kmptemplate.feature.settings.api.SettingsRoute
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

internal val appNavSavedStateConfig = SavedStateConfiguration {
    serializersModule = SerializersModule {
        polymorphic(NavKey::class) {
            subclass(HomeRoute::class, HomeRoute.serializer())
            subclass(ListRoute::class, ListRoute.serializer())
            subclass(DetailRoute::class, DetailRoute.serializer())
            subclass(SettingsRoute::class, SettingsRoute.serializer())
        }
    }
}
