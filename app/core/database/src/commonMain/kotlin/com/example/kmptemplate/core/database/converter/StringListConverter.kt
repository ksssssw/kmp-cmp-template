package com.example.kmptemplate.core.database.converter

import androidx.room.TypeConverter
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.json.Json

class StringListConverter {

    @TypeConverter
    fun fromStringList(value: List<String>): String =
        json.encodeToString(serializer, value)

    @TypeConverter
    fun toStringList(value: String): List<String> =
        json.decodeFromString(serializer, value)

    private companion object {
        val json = Json
        val serializer = ListSerializer(String.serializer())
    }
}
