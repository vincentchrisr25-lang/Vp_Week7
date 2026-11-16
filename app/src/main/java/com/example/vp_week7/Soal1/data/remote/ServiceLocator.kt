package com.example.vp_week7.Soal1.data.remote

import com.example.vp_week7.Soal1.data.repository.PokemonRepository
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ServiceLocator {
    private const val BASE_URL = "https://www.pokemonpricetracker.com/"
    private const val API_KEY = "pokeprice_free_0192bf5a7ba8d28acd3eb02f7329e041ed853db67cf9df0a"

    private val httpClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .addInterceptor(ApiKeyInterceptor(API_KEY))
            .build()
    }

    val pokemonApi: PokemonApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(httpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PokemonApi::class.java)
    }

    val pokemonRepository: PokemonRepository by lazy {
        PokemonRepository(pokemonApi)
    }
}
