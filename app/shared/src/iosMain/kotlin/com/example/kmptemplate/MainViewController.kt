package com.example.kmptemplate

import androidx.compose.ui.window.ComposeUIViewController
import com.example.kmptemplate.di.initKoin

fun MainViewController() = ComposeUIViewController {
    AppRoot()
}

// iOSApp.swift의 init()에서 호출 (MainViewControllerKt.doInitKoin())
fun initKoin() {
    initKoin(config = null)
}
