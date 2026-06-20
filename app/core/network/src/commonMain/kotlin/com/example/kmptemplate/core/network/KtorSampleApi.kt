package com.example.kmptemplate.core.network

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class KtorSampleApi(
    private val client: HttpClient,
) : SampleApi {

    override suspend fun getItems(): List<ItemDto> =
        client.get("$BASE_URL/posts").body()

    private companion object {
        const val BASE_URL = "https://jsonplaceholder.typicode.com"
    }
}
