package com.example.kmptemplate.feature.list.api

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface ListNavKey : NavKey

@Serializable
data object ListRoute : ListNavKey
