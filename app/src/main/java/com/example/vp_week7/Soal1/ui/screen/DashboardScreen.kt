package com.example.vp_week7.Soal1.ui.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.vp_week7.Soal1.ui.theme.BorderColor
import com.example.vp_week7.Soal1.ui.theme.CardColor
import com.example.vp_week7.Soal1.ui.theme.DarkBackground
import com.example.vp_week7.Soal1.ui.theme.GreyText
import com.example.vp_week7.Soal1.ui.theme.PokeRed
import com.example.vp_week7.Soal1.ui.widgets.PokemonCardItem
import com.example.vp_week7.Soal1.ui.widgets.PokemonErrorWidget
import com.example.vp_week7.Soal1.ui.widgets.PokemonHeaderBar
import com.example.vp_week7.Soal1.ui.widgets.PokemonLoadingWidget
import com.example.vp_week7.Soal1.viewmodel.PokemonViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    pokemonViewModel: PokemonViewModel
) {
    val chipScrollState = rememberScrollState()
    val currentSelectedCard = pokemonViewModel.selectedCard

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            PokemonHeaderBar()

            HorizontalDivider(color = BorderColor, thickness = 1.dp)

            OutlinedTextField(
                value = pokemonViewModel.searchText,
                onValueChange = { newValue ->
                    pokemonViewModel.onSearchTextChanged(newValue)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                shape = RoundedCornerShape(14.dp),
                singleLine = true,
                placeholder = {
                    Text(
                        text = ("Search Pokemon card..."),
                        color = GreyText,
                        fontSize = 14.sp
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search",
                        tint = PokeRed
                    )
                },
                trailingIcon = {
                    if (pokemonViewModel.searchText.isNotEmpty()) {
                        IconButton(
                            onClick = { pokemonViewModel.onClearSearch() }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Clear",
                                tint = GreyText
                            )
                        }
                    }
                },
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(
                    onSearch = { pokemonViewModel.onSubmitSearch() }
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = CardColor,
                    unfocusedContainerColor = CardColor,
                    focusedBorderColor = BorderColor,
                    unfocusedBorderColor = BorderColor,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    cursorColor = PokeRed
                )
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(chipScrollState)
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                for (pokemonName in pokemonViewModel.quickFilterNames) {
                    val isSelected = pokemonViewModel.selectedChipName.equals(pokemonName, ignoreCase = true)
                    Surface(
                        modifier = Modifier.clickable {
                            pokemonViewModel.onChipSelected(pokemonName)
                        },
                        shape = RoundedCornerShape(20.dp),
                        color = if (isSelected) Color(0xFF232C3B) else CardColor,
                        border = BorderStroke(
                            width = 1.dp,
                            color = if (isSelected) Color(0xFF42526B) else BorderColor
                        )
                    ) {
                        Text(
                            text = (pokemonName),
                            color = Color.White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                    }
                }
            }

            if (pokemonViewModel.isLoading) {
                PokemonLoadingWidget()
            } else if (pokemonViewModel.errorMessage.isNotEmpty()) {
                PokemonErrorWidget(
                    errorText = pokemonViewModel.errorMessage,
                    onRetryClick = {
                        val targetQuery = if (pokemonViewModel.searchText.isNotEmpty()) {
                            pokemonViewModel.searchText
                        } else {
                            "Charizard"
                        }
                        pokemonViewModel.fetchCardsFromApi(targetQuery)
                    }
                )
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item(span = { GridItemSpan(2) }) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            val totalResultCount = pokemonViewModel.cardList.size.toString()
                            Text(
                                text = ("Market Results (" + totalResultCount + ")"),
                                color = Color.White,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = ("USD • Near Mint"),
                                color = Color(0xFF4A78B8),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }

                    items(pokemonViewModel.cardList) { singleCard ->
                        PokemonCardItem(
                            cardData = singleCard,
                            onCardClick = {
                                pokemonViewModel.onCardClicked(singleCard)
                            }
                        )
                    }
                }
            }
        }

        if (currentSelectedCard != null) {
            val bottomSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
            ModalBottomSheet(
                onDismissRequest = { pokemonViewModel.onCloseDetail() },
                sheetState = bottomSheetState,
                containerColor = DarkBackground,
                dragHandle = null
            ) {
                DetailScreen(
                    cardItem = currentSelectedCard,
                    onDismiss = { pokemonViewModel.onCloseDetail() }
                )
            }
        }
    }
}
