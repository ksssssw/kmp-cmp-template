package com.example.kmptemplate.core.database.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import org.koin.core.module.Module
import org.koin.dsl.module
import com.example.kmptemplate.core.database.AppDatabase
import com.example.kmptemplate.core.database.DATABASE_FILE_NAME

actual val databasePlatformModule: Module = module {
    single<RoomDatabase.Builder<AppDatabase>> {
        val context = get<Context>()
        Room.databaseBuilder<AppDatabase>(
            context = context,
            name = context.getDatabasePath(DATABASE_FILE_NAME).absolutePath,
        )
    }
}
