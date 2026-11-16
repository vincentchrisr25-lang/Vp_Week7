package com.example.vp_week7.Soal1.data.remote

import com.example.vp_week7.Soal1.data.dto.PokemonResponseDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface PokemonApi {
    @GET("api/v2/cards")
    suspend fun searchPokemonCards(
        @Query("search") searchName: String,
        @Query("limit") limitCount: Int = 20
    ): Response<PokemonResponseDto>
}
