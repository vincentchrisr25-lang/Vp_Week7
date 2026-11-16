package com.example.vp_week7.Soal2.data.remote

import com.example.vp_week7.Soal2.data.dto.AlbumListResponseDto
import com.example.vp_week7.Soal2.data.dto.ArtistSearchResponseDto
import com.example.vp_week7.Soal2.data.dto.TrackListResponseDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface AudioDbApi {
    @GET("search.php")
    suspend fun searchArtistByName(
        @Query("s") artistName: String
    ): Response<ArtistSearchResponseDto>

    @GET("searchalbum.php")
    suspend fun searchAlbumsByArtist(
        @Query("s") artistName: String
    ): Response<AlbumListResponseDto>

    @GET("album.php")
    suspend fun getAlbumDetailById(
        @Query("m") albumId: String
    ): Response<AlbumListResponseDto>

    @GET("track.php")
    suspend fun getTracksByAlbumId(
        @Query("m") albumId: String
    ): Response<TrackListResponseDto>
}
