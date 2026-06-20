package com.example.kmptemplate.feature.detail.impl

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.example.kmptemplate.feature.detail.api.DetailRoute

fun EntryProviderScope<NavKey>.detailEntryBuilder() {
    entry<DetailRoute> { route ->
        DetailScreen(itemId = route.itemId)
    }
}
