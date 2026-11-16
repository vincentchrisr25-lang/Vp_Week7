package com.example.vp_week7.Soal2.data.repository

import com.example.vp_week7.Soal2.data.remote.AudioDbApi
import com.example.vp_week7.Soal2.model.Album
import com.example.vp_week7.Soal2.model.Artist
import com.example.vp_week7.Soal2.model.Track
import com.example.vp_week7.Soal2.util.ApiResult
import com.example.vp_week7.Soal2.util.safeApiCall

class MusicRepository(private val api: AudioDbApi) {
    suspend fun fetchArtistByName(artistName: String): ApiResult<Artist> {
        val result = safeApiCall { api.searchArtistByName(artistName) }
        return when (result) {
            is ApiResult.Success -> {
                val list = result.data.artists
                if (!list.isNullOrEmpty()) {
                    ApiResult.Success(list[0].toDomainModel())
                } else {
                    ApiResult.Error("Artis \"" + artistName + "\" tidak ditemukan")
                }
            }
            is ApiResult.Error -> ApiResult.Error(result.message)
        }
    }

    suspend fun fetchAlbumsByArtist(artistName: String): ApiResult<List<Album>> {
        val result = safeApiCall { api.searchAlbumsByArtist(artistName) }
        return when (result) {
            is ApiResult.Success -> {
                val dtoList = result.data.album ?: emptyList()
                val mappedAlbums = dtoList.map { dto -> dto.toDomainModel() }
                ApiResult.Success(mappedAlbums)
            }
            is ApiResult.Error -> ApiResult.Error(result.message)
        }
    }

    suspend fun fetchAlbumDetail(albumId: String): ApiResult<Album> {
        val result = safeApiCall { api.getAlbumDetailById(albumId) }
        return when (result) {
            is ApiResult.Success -> {
                val list = result.data.album
                if (!list.isNullOrEmpty()) {
                    ApiResult.Success(list[0].toDomainModel())
                } else {
                    ApiResult.Error("Detail album tidak ditemukan")
                }
            }
            is ApiResult.Error -> ApiResult.Error(result.message)
        }
    }

    suspend fun fetchAlbumTracks(albumId: String): ApiResult<List<Track>> {
        val result = safeApiCall { api.getTracksByAlbumId(albumId) }
        return when (result) {
            is ApiResult.Success -> {
                val dtoList = result.data.track ?: emptyList()
                val mappedTracks = dtoList.mapIndexed { index, dto ->
                    dto.toDomainModel(index + 1)
                }
                ApiResult.Success(mappedTracks)
            }
            is ApiResult.Error -> ApiResult.Error(result.message)
        }
    }
}
