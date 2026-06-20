package com.example.kmptemplate.core.database

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor
import androidx.room.TypeConverters
import com.example.kmptemplate.core.database.converter.StringListConverter
import com.example.kmptemplate.core.database.dao.ItemDao
import com.example.kmptemplate.core.database.dao.SyncMetadataDao
import com.example.kmptemplate.core.database.entity.ItemEntity
import com.example.kmptemplate.core.database.entity.SyncMetadataEntity

@Database(
    entities = [
        ItemEntity::class,
        SyncMetadataEntity::class,
    ],
    version = 1,
    exportSchema = true,
)
@TypeConverters(StringListConverter::class)
@ConstructedBy(AppDatabaseConstructor::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun itemDao(): ItemDao
    abstract fun syncMetadataDao(): SyncMetadataDao
}

// actual은 KSP가 타겟별로 생성
@Suppress("NO_ACTUAL_FOR_EXPECT", "KotlinNoActualForExpect")
expect object AppDatabaseConstructor : RoomDatabaseConstructor<AppDatabase> {
    override fun initialize(): AppDatabase
}
