package com.example.vp_week7.Soal2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vp_week7.Soal2.data.remote.ServiceLocator
import com.example.vp_week7.Soal2.model.Album
import com.example.vp_week7.Soal2.model.Artist
import com.example.vp_week7.Soal2.model.Track
import com.example.vp_week7.Soal2.util.ApiResult
import kotlinx.coroutines.launch

class MusicViewModel : ViewModel() {
    private val repository = ServiceLocator.musicRepository

    var searchQuery by mutableStateOf("Coldplay")
    var artistInfo by mutableStateOf<Artist?>(null)
    var albumList by mutableStateOf<List<Album>>(emptyList())
    var isMainLoading by mutableStateOf(false)
    var mainErrorMessage by mutableStateOf("")
    var isArtistBioExpanded by mutableStateOf(false)

    var selectedAlbumDetail by mutableStateOf<Album?>(null)
    var trackList by mutableStateOf<List<Track>>(emptyList())
    var isDetailLoading by mutableStateOf(false)
    var detailErrorMessage by mutableStateOf("")
    var isAlbumDescExpanded by mutableStateOf(false)

    init {
        loadArtistAndAlbums("Coldplay")
    }

    fun onSearchInputChanged(newValue: String) {
        searchQuery = newValue
    }

    fun onClearSearchInput() {
        searchQuery = ""
    }

    fun onSubmitArtistSearch() {
        if (searchQuery.isNotEmpty()) {
            loadArtistAndAlbums(searchQuery)
        }
    }

    fun toggleArtistBio() {
        isArtistBioExpanded = !isArtistBioExpanded
    }

    fun toggleAlbumDescription() {
        isAlbumDescExpanded = !isAlbumDescExpanded
    }

    fun loadArtistAndAlbums(artistName: String) {
        viewModelScope.launch {
            isMainLoading = true
            mainErrorMessage = ""
            isArtistBioExpanded = false

            val artistResult = repository.fetchArtistByName(artistName)
            val albumResult = repository.fetchAlbumsByArtist(artistName)

            when (artistResult) {
                is ApiResult.Success -> {
                    artistInfo = artistResult.data
                    if (albumResult is ApiResult.Success) {
                        albumList = albumResult.data
                    } else {
                        albumList = emptyList()
                    }
                }
                is ApiResult.Error -> {
                    artistInfo = null
                    albumList = emptyList()
                    mainErrorMessage = artistResult.message
                }
            }
            isMainLoading = false
        }
    }

    fun openAlbumDetailPage(clickedAlbum: Album) {
        val targetAlbumId = clickedAlbum.id
        selectedAlbumDetail = clickedAlbum
        isAlbumDescExpanded = false
        trackList = emptyList()

        if (targetAlbumId.isEmpty()) {
            return
        }

        viewModelScope.launch {
            isDetailLoading = true
            detailErrorMessage = ""

            val detailResult = repository.fetchAlbumDetail(targetAlbumId)
            val trackResult = repository.fetchAlbumTracks(targetAlbumId)

            if (detailResult is ApiResult.Success) {
                selectedAlbumDetail = detailResult.data
            }

            when (trackResult) {
                is ApiResult.Success -> {
                    trackList = trackResult.data
                }
                is ApiResult.Error -> {
                    detailErrorMessage = trackResult.message
                }
            }
            isDetailLoading = false
        }
    }

    fun closeAlbumDetailPage() {
        selectedAlbumDetail = null
        trackList = emptyList()
        detailErrorMessage = ""
    }
}
