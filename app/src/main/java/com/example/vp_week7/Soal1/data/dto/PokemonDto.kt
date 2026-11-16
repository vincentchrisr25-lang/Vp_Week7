package com.example.vp_week7.Soal1.data.dto

data class PokemonResponseDto(
    val data: List<PokemonCardDto>? = emptyList()
)

data class PokemonCardDto(
    val id: String? = "",
    val name: String? = "",
    val setName: String? = "",
    val cardNumber: String? = "",
    val rarity: String? = "",
    val hp: String? = "",
    val artist: String? = "",
    val pokemonType: String? = "",
    val imageCdnUrl: String? = "",
    val imageCdnUrl400: String? = "",
    val imageCdnUrl800: String? = "",
    val imageUrl: String? = "",
    val prices: PokemonPriceDto? = null
)

data class PokemonPriceDto(
    val market: Double? = 0.0,
    val low: Double? = 0.0,
    val sellers: Int? = 0,
    val listings: Int? = 0,
    val primaryPrinting: String? = ""
)
