package com.example.vp_week7.Soal1.data.repository

import com.example.vp_week7.Soal1.data.dto.PokemonCardDto
import com.example.vp_week7.Soal1.model.PokemonCard

fun PokemonCardDto.toDomainModel(): PokemonCard {
    val smallPic = imageCdnUrl400 ?: imageCdnUrl ?: imageUrl ?: ""
    val largePic = imageCdnUrl800 ?: imageCdnUrl ?: imageUrl ?: ""

    return PokemonCard(
        id = id ?: "",
        name = name ?: "Unknown Card",
        setName = setName ?: "Unknown Set",
        cardNumber = cardNumber ?: "-",
        rarity = rarity ?: "Common",
        hp = hp ?: "",
        illustrator = artist ?: "Unknown",
        cardType = pokemonType ?: "Colorless",
        smallImageUrl = smallPic,
        largeImageUrl = largePic,
        marketPrice = prices?.market ?: 0.0,
        lowestPrice = prices?.low ?: 0.0,
        activeListings = prices?.listings ?: 0,
        verifiedSellers = prices?.sellers ?: 0,
        primaryPrinting = prices?.primaryPrinting ?: "Holofoil"
    )
}
