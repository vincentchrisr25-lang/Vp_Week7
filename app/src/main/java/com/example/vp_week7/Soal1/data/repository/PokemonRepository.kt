package com.example.vp_week7.Soal1.data.repository

import com.example.vp_week7.Soal1.data.remote.PokemonApi
import com.example.vp_week7.Soal1.model.PokemonCard
import com.example.vp_week7.Soal1.util.ApiResult
import com.example.vp_week7.Soal1.util.safeApiCall

class PokemonRepository(private val api: PokemonApi) {
    suspend fun getCardsByQuery(queryName: String): ApiResult<List<PokemonCard>> {
        val apiResult = safeApiCall {
            api.searchPokemonCards(searchName = queryName, limitCount = 20)
        }
        return when (apiResult) {
            is ApiResult.Success -> {
                val dtoList = apiResult.data.data ?: emptyList()
                val mappedList = dtoList.map { itemDto ->
                    itemDto.toDomainModel()
                }
                ApiResult.Success(mappedList)
            }
            is ApiResult.Error -> {
                ApiResult.Error(apiResult.message)
            }
        }
    }
}
