package com.example.vp_week7.Soal2.model

data class Artist(
    val id: String,
    val name: String,
    val genre: String,
    val country: String,
    val biography: String,
    val thumbUrl: String,
    val bannerUrl: String
)

data class Album(
    val id: String,
    val artistId: String,
    val title: String,
    val artistName: String,
    val releaseYear: String,
    val genre: String,
    val coverUrl: String,
    val description: String
)

data class Track(
    val id: String,
    val albumId: String,
    val title: String,
    val genre: String,
    val durationText: String,
    val trackNumber: Int
)
