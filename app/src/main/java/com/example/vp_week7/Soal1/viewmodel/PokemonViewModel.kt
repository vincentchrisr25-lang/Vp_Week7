package com.example.vp_week7.Soal1.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vp_week7.Soal1.data.remote.ServiceLocator
import com.example.vp_week7.Soal1.model.PokemonCard
import com.example.vp_week7.Soal1.util.ApiResult
import kotlinx.coroutines.launch

class PokemonViewModel : ViewModel() {
    private val repository = ServiceLocator.pokemonRepository

    var cardList by mutableStateOf<List<PokemonCard>>(emptyList())
    var searchText by mutableStateOf("Charizard")
    var selectedChipName by mutableStateOf("Charizard")
    var isLoading by mutableStateOf(false)
    var errorMessage by mutableStateOf("")
    var selectedCard by mutableStateOf<PokemonCard?>(null)

    val quickFilterNames = listOf("Charizard", "Pikachu", "Mewtwo", "Gengar", "Umbreon", "Rayquaza")

    init {
        fetchCardsFromApi("Charizard")
    }

    fun onSearchTextChanged(newText: String) {
        searchText = newText
    }

    fun onClearSearch() {
        searchText = ""
        selectedChipName = ""
    }

    fun onChipSelected(chipName: String) {
        selectedChipName = chipName
        searchText = chipName
        fetchCardsFromApi(chipName)
    }

    fun onSubmitSearch() {
        if (searchText.isNotEmpty()) {
            selectedChipName = searchText
            fetchCardsFromApi(searchText)
        }
    }

    fun onCardClicked(cardItem: PokemonCard) {
        selectedCard = cardItem
    }

    fun onCloseDetail() {
        selectedCard = null
    }

    fun fetchCardsFromApi(queryName: String) {
        viewModelScope.launch {
            isLoading = true
            errorMessage = ""
            val result = repository.getCardsByQuery(queryName)
            when (result) {
                is ApiResult.Success -> {
                    cardList = result.data
                }
                is ApiResult.Error -> {
                    errorMessage = result.message
                    cardList = emptyList()
                }
            }
            isLoading = false
        }
    }
}
