package com.example.kmptemplate.core.common.id

import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
fun newUuid(): String = Uuid.random().toString()
