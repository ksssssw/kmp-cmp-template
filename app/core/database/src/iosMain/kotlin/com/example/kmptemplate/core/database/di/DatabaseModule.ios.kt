package com.example.kmptemplate.core.database.di

import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.cinterop.ExperimentalForeignApi
import org.koin.core.module.Module
import org.koin.dsl.module
import com.example.kmptemplate.core.database.AppDatabase
import com.example.kmptemplate.core.database.DATABASE_FILE_NAME
import platform.Foundation.NSDocumentDirectory
import platform.Foundation.NSFileManager
import platform.Foundation.NSUserDomainMask

actual val databasePlatformModule: Module = module {
    single<RoomDatabase.Builder<AppDatabase>> {
        @OptIn(ExperimentalForeignApi::class)
        val documentDirectory = NSFileManager.defaultManager.URLForDirectory(
            directory = NSDocumentDirectory,
            inDomain = NSUserDomainMask,
            appropriateForURL = null,
            create = false,
            error = null,
        )
        val path = requireNotNull(documentDirectory?.path) { "iOS Document directory를 찾을 수 없습니다" }
        Room.databaseBuilder<AppDatabase>(name = "$path/$DATABASE_FILE_NAME")
    }
}
