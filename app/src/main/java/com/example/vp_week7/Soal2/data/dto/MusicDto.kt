package com.example.vp_week7.Soal2.data.dto

data class ArtistSearchResponseDto(
    val artists: List<ArtistDto>? = emptyList()
)

data class ArtistDto(
    val idArtist: String? = "",
    val strArtist: String? = "",
    val strGenre: String? = "",
    val strCountry: String? = "",
    val strBiography: String? = "",
    val strBiographyEN: String? = "",
    val strArtistThumb: String? = "",
    val strArtistBanner: String? = "",
    val strArtistFanart: String? = "",
    val strArtistWideThumb: String? = ""
)

data class AlbumListResponseDto(
    val album: List<AlbumDto>? = emptyList()
)

data class AlbumDto(
    val idAlbum: String? = "",
    val idArtist: String? = "",
    val strAlbum: String? = "",
    val strArtist: String? = "",
    val intYearReleased: String? = "",
    val strGenre: String? = "",
    val strAlbumThumb: String? = "",
    val strDescription: String? = "",
    val strDescriptionEN: String? = ""
)

data class TrackListResponseDto(
    val track: List<TrackDto>? = emptyList()
)

data class TrackDto(
    val idTrack: String? = "",
    val idAlbum: String? = "",
    val strTrack: String? = "",
    val strGenre: String? = "",
    val intDuration: String? = "",
    val intTrackNumber: String? = ""
)
