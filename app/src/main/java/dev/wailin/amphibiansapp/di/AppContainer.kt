package dev.wailin.amphibiansapp.di

import dev.wailin.amphibiansapp.data.AmphibiansRepository
import dev.wailin.amphibiansapp.data.AmphibiansRepositoryImpl
import dev.wailin.amphibiansapp.network.AmphibiansApiService
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

interface AppContainer {
    val amphibiansRepository: AmphibiansRepository
}

class DefaultAppContainer : AppContainer {
    companion object {
        private const val BASE_URL = "https://android-kotlin-fun-mars-server.appspot.com/"
    }

    private val retrofit: Retrofit = Retrofit.Builder()
        .addConverterFactory(
            Json.asConverterFactory(
                "application/json; charset=utf-8".toMediaType()
            )
        )
        .baseUrl(BASE_URL)
        .build()

    private val retrofitService: AmphibiansApiService by lazy {
        retrofit.create(AmphibiansApiService::class.java)
    }

    override val amphibiansRepository: AmphibiansRepository by lazy {
        AmphibiansRepositoryImpl(retrofitService)
    }
}