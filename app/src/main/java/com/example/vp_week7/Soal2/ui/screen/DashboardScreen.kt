package com.example.vp_week7.Soal2.ui.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.vp_week7.Soal2.model.Album
import com.example.vp_week7.Soal2.ui.theme.BadgeGreenBg
import com.example.vp_week7.Soal2.ui.theme.BadgeGreenBorder
import com.example.vp_week7.Soal2.ui.theme.DarkScreenBg
import com.example.vp_week7.Soal2.ui.theme.GreySubText
import com.example.vp_week7.Soal2.ui.theme.MusicGreen
import com.example.vp_week7.Soal2.ui.theme.SearchBorderColor
import com.example.vp_week7.Soal2.ui.theme.SearchFieldBg
import com.example.vp_week7.Soal2.ui.widgets.AlbumGridItem
import com.example.vp_week7.Soal2.ui.widgets.MusicErrorWidget
import com.example.vp_week7.Soal2.ui.widgets.MusicLoadingWidget
import com.example.vp_week7.Soal2.ui.widgets.MusicTopHeader
import com.example.vp_week7.Soal2.viewmodel.MusicViewModel

@Composable
fun DashboardScreen(
    musicViewModel: MusicViewModel,
    onNavigateToDetail: (Album) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkScreenBg)
    ) {
        MusicTopHeader()

        OutlinedTextField(
            value = musicViewModel.searchQuery,
            onValueChange = { newText ->
                musicViewModel.onSearchInputChanged(newText)
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp),
            shape = RoundedCornerShape(26.dp),
            singleLine = true,
            placeholder = {
                Text(
                    text = ("Cari nama artis..."),
                    color = GreySubText,
                    fontSize = 14.sp
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search",
                    tint = MusicGreen
                )
            },
            trailingIcon = {
                if (musicViewModel.searchQuery.isNotEmpty()) {
                    IconButton(onClick = { musicViewModel.onClearSearchInput() }) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Clear",
                            tint = GreySubText
                        )
                    }
                }
            },
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(
                onSearch = { musicViewModel.onSubmitArtistSearch() }
            ),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = SearchFieldBg,
                unfocusedContainerColor = SearchFieldBg,
                focusedBorderColor = SearchBorderColor,
                unfocusedBorderColor = SearchBorderColor,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                cursorColor = MusicGreen
            )
        )

        if (musicViewModel.isMainLoading) {
            MusicLoadingWidget()
        } else if (musicViewModel.mainErrorMessage.isNotEmpty()) {
            MusicErrorWidget(
                errorMessage = musicViewModel.mainErrorMessage,
                onRetryClick = {
                    val retryQuery = if (musicViewModel.searchQuery.isNotEmpty()) {
                        musicViewModel.searchQuery
                    } else {
                        "Coldplay"
                    }
                    musicViewModel.loadArtistAndAlbums(retryQuery)
                }
            )
        } else {
            val currentArtist = musicViewModel.artistInfo
            if (currentArtist != null) {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    item(span = { GridItemSpan(2) }) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(195.dp)
                                .clip(RoundedCornerShape(18.dp))
                                .background(Color(0xFF1A1F26))
                        ) {
                            AsyncImage(
                                model = currentArtist.bannerUrl,
                                contentDescription = currentArtist.name,
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )

                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        brush = Brush.verticalGradient(
                                            colors = listOf(
                                                Color.Transparent,
                                                Color(0x66000000),
                                                Color(0xE60D1114)
                                            )
                                        )
                                    )
                            )

                            Row(
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                AsyncImage(
                                    model = currentArtist.thumbUrl,
                                    contentDescription = currentArtist.name,
                                    modifier = Modifier
                                        .size(46.dp)
                                        .clip(CircleShape)
                                        .border(1.dp, Color(0xFF3A4452), CircleShape),
                                    contentScale = ContentScale.Crop
                                )

                                Column {
                                    Text(
                                        text = (currentArtist.name),
                                        color = Color.White,
                                        fontSize = 22.sp,
                                        fontWeight = FontWeight.Bold
                                    )

                                    Row(
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = (currentArtist.genre),
                                            color = MusicGreen,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        if (currentArtist.country.isNotEmpty()) {
                                            Text(
                                                text = ("  •  " + currentArtist.country),
                                                color = Color(0xFFD0D5DD),
                                                fontSize = 11.sp
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    if (currentArtist.biography.isNotEmpty()) {
                        item(span = { GridItemSpan(2) }) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 4.dp)
                            ) {
                                Text(
                                    text = ("Tentang Artis"),
                                    color = Color.White,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(bottom = 6.dp)
                                )

                                Text(
                                    text = (currentArtist.biography),
                                    color = GreySubText,
                                    fontSize = 13.sp,
                                    lineHeight = 19.sp,
                                    maxLines = if (musicViewModel.isArtistBioExpanded) Int.MAX_VALUE else 3,
                                    overflow = TextOverflow.Ellipsis
                                )

                                Text(
                                    text = (if (musicViewModel.isArtistBioExpanded) "Tutup ringkasan" else "Baca selengkapnya"),
                                    color = MusicGreen,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier
                                        .padding(top = 8.dp)
                                        .clickable { musicViewModel.toggleArtistBio() }
                                )
                            }
                        }
                    }

                    item(span = { GridItemSpan(2) }) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 8.dp, bottom = 2.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = ("Diskografi Album"),
                                    color = Color.White,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = ("Koleksi rilisan resmi"),
                                    color = GreySubText,
                                    fontSize = 11.sp
                                )
                            }

                            Surface(
                                color = BadgeGreenBg,
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(1.dp, BadgeGreenBorder)
                            ) {
                                val totalAlbums = musicViewModel.albumList.size.toString()
                                Text(
                                    text = (totalAlbums + " Album"),
                                    color = MusicGreen,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }

                    items(musicViewModel.albumList) { singleAlbum ->
                        AlbumGridItem(
                            albumItem = singleAlbum,
                            onAlbumClick = {
                                onNavigateToDetail(singleAlbum)
                            }
                        )
                    }
                }
            }
        }
    }
}
