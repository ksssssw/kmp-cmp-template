package com.example.kmptemplate.feature.detail.api

import androidx.navigation3.runtime.NavKey
import com.example.kmptemplate.core.navigation.Navigator
import kotlinx.serialization.Serializable

@Serializable
sealed interface DetailNavKey : NavKey

/** 파라미터를 전달하는 push 라우트 예시. */
@Serializable
data class DetailRoute(val itemId: String) : DetailNavKey

fun Navigator.navigateToDetail(itemId: String) = navigate(DetailRoute(itemId))
