package com.example.kmptemplate.feature.home.api

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface HomeNavKey : NavKey

@Serializable
data object HomeRoute : HomeNavKey
