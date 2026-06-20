package com.example.kmptemplate

import android.app.Application
import org.koin.android.ext.koin.androidContext
import com.example.kmptemplate.di.initKoin

class AppApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@AppApplication)
        }
    }
}
