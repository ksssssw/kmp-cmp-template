package com.example.kmptemplate.feature.list.impl

import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val listModule = module {
    viewModel { ListViewModel(get()) }
}
