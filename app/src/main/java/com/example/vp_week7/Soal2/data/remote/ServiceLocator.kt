package com.example.vp_week7.Soal2.data.remote

import com.example.vp_week7.Soal2.data.repository.MusicRepository
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ServiceLocator {
    private const val API_KEY = "123"
    private const val BASE_URL = "https://www.theaudiodb.com/api/v1/json/" + API_KEY + "/"

    private val okHttpClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .addInterceptor(ApiKeyInterceptor(API_KEY))
            .build()
    }

    val audioDbApi: AudioDbApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(AudioDbApi::class.java)
    }

    val musicRepository: MusicRepository by lazy {
        MusicRepository(audioDbApi)
    }
}
