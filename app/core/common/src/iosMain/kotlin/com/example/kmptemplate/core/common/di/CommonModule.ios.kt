package com.example.kmptemplate.core.common.di

import kotlinx.cinterop.ExperimentalForeignApi
import org.koin.core.module.Module
import org.koin.dsl.module
import com.example.kmptemplate.core.common.datastore.PREFERENCES_FILE_NAME
import com.example.kmptemplate.core.common.datastore.createPreferencesDataStore
import platform.Foundation.NSDocumentDirectory
import platform.Foundation.NSFileManager
import platform.Foundation.NSUserDomainMask

actual val commonPlatformModule: Module = module {
    single {
        createPreferencesDataStore {
            @OptIn(ExperimentalForeignApi::class)
            val documentDirectory = NSFileManager.defaultManager.URLForDirectory(
                directory = NSDocumentDirectory,
                inDomain = NSUserDomainMask,
                appropriateForURL = null,
                create = false,
                error = null,
            )
            requireNotNull(documentDirectory?.path) { "iOS Document directory를 찾을 수 없습니다" } +
                "/$PREFERENCES_FILE_NAME"
        }
    }
}
