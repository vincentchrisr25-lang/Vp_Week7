package com.example.vp_week7.Soal1.model

data class PokemonCard(
    val id: String,
    val name: String,
    val setName: String,
    val cardNumber: String,
    val rarity: String,
    val hp: String,
    val illustrator: String,
    val cardType: String,
    val smallImageUrl: String,
    val largeImageUrl: String,
    val marketPrice: Double,
    val lowestPrice: Double,
    val activeListings: Int,
    val verifiedSellers: Int,
    val primaryPrinting: String
)
