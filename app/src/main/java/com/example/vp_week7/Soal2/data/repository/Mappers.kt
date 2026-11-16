package com.example.vp_week7.Soal2.data.repository

import com.example.vp_week7.Soal2.data.dto.AlbumDto
import com.example.vp_week7.Soal2.data.dto.ArtistDto
import com.example.vp_week7.Soal2.data.dto.TrackDto
import com.example.vp_week7.Soal2.model.Album
import com.example.vp_week7.Soal2.model.Artist
import com.example.vp_week7.Soal2.model.Track
import java.util.Locale

fun ArtistDto.toDomainModel(): Artist {
    val thumbPic = strArtistThumb ?: ""
    val bannerPic = when {
        !strArtistFanart.isNullOrEmpty() -> strArtistFanart
        !strArtistWideThumb.isNullOrEmpty() -> strArtistWideThumb
        !strArtistBanner.isNullOrEmpty() -> strArtistBanner
        else -> thumbPic
    }
    val bioContent = if (!strBiographyEN.isNullOrEmpty()) {
        strBiographyEN
    } else {
        strBiography ?: ""
    }

    return Artist(
        id = idArtist ?: "",
        name = strArtist ?: "Unknown Artist",
        genre = if (!strGenre.isNullOrEmpty()) strGenre else "Music",
        country = strCountry ?: "",
        biography = bioContent,
        thumbUrl = thumbPic,
        bannerUrl = bannerPic
    )
}

fun AlbumDto.toDomainModel(): Album {
    val descContent = if (!strDescriptionEN.isNullOrEmpty()) {
        strDescriptionEN
    } else {
        strDescription ?: ""
    }

    return Album(
        id = idAlbum ?: "",
        artistId = idArtist ?: "",
        title = strAlbum ?: "Unknown Album",
        artistName = strArtist ?: "Unknown Artist",
        releaseYear = intYearReleased ?: "-",
        genre = if (!strGenre.isNullOrEmpty()) strGenre else "Pop-Rock",
        coverUrl = strAlbumThumb ?: "",
        description = descContent
    )
}

fun TrackDto.toDomainModel(defaultIndex: Int): Track {
    val millisValue = intDuration?.toLongOrNull() ?: 0L
    val formattedDuration = if (millisValue <= 0L) {
        "00:00"
    } else {
        val totalSeconds = millisValue / 1000L
        val minutesPart = totalSeconds / 60L
        val secondsPart = totalSeconds % 60L
        String.format(Locale.US, "%02d:%02d", minutesPart, secondsPart)
    }

    val numberValue = intTrackNumber?.toIntOrNull() ?: defaultIndex

    return Track(
        id = idTrack ?: "",
        albumId = idAlbum ?: "",
        title = strTrack ?: "Unknown Track",
        genre = if (!strGenre.isNullOrEmpty()) strGenre else "Pop-Rock",
        durationText = formattedDuration,
        trackNumber = numberValue
    )
}
