package com.example.kmptemplate.core.common.di

import android.content.Context
import org.koin.core.module.Module
import org.koin.dsl.module
import com.example.kmptemplate.core.common.datastore.PREFERENCES_FILE_NAME
import com.example.kmptemplate.core.common.datastore.createPreferencesDataStore

actual val commonPlatformModule: Module = module {
    single {
        createPreferencesDataStore {
            get<Context>().filesDir.resolve(PREFERENCES_FILE_NAME).absolutePath
        }
    }
}
