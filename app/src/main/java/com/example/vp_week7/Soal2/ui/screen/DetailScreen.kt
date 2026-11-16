package com.example.vp_week7.Soal2.ui.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.vp_week7.Soal2.ui.theme.BadgeGreenBg
import com.example.vp_week7.Soal2.ui.theme.DarkScreenBg
import com.example.vp_week7.Soal2.ui.theme.GreySubText
import com.example.vp_week7.Soal2.ui.theme.MusicGreen
import com.example.vp_week7.Soal2.ui.widgets.MusicErrorWidget
import com.example.vp_week7.Soal2.ui.widgets.MusicLoadingWidget
import com.example.vp_week7.Soal2.ui.widgets.TrackRowItem
import com.example.vp_week7.Soal2.viewmodel.MusicViewModel

@Composable
fun DetailScreen(
    musicViewModel: MusicViewModel,
    onBackClick: () -> Unit
) {
    val albumData = musicViewModel.selectedAlbumDetail
    val trackList = musicViewModel.trackList

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkScreenBg)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { onBackClick() }) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.White
                )
            }
            Text(
                text = ("Detail Album"),
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        if (musicViewModel.isDetailLoading) {
            MusicLoadingWidget(loadingMessage = "Memuat detail album & track list...")
        } else if (musicViewModel.detailErrorMessage.isNotEmpty()) {
            MusicErrorWidget(
                errorMessage = musicViewModel.detailErrorMessage,
                onRetryClick = {
                    if (albumData != null) {
                        musicViewModel.openAlbumDetailPage(albumData)
                    }
                }
            )
        } else if (albumData != null) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp)
            ) {
                item {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(230.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(Color(0xFF1A1F26))
                        ) {
                            AsyncImage(
                                model = albumData.coverUrl,
                                contentDescription = albumData.title,
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                        }

                        Text(
                            text = (albumData.title),
                            color = Color.White,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(top = 18.dp, start = 12.dp, end = 12.dp)
                        )

                        Text(
                            text = (albumData.artistName),
                            color = MusicGreen,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.padding(top = 4.dp)
                        )

                        Row(
                            modifier = Modifier.padding(top = 12.dp, bottom = 20.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Surface(
                                color = Color(0xFF171C22),
                                shape = RoundedCornerShape(16.dp),
                                border = BorderStroke(1.dp, Color(0xFF27303B))
                            ) {
                                Text(
                                    text = ("Tahun " + albumData.releaseYear),
                                    color = GreySubText,
                                    fontSize = 11.sp,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }

                            Surface(
                                color = Color(0xFF171C22),
                                shape = RoundedCornerShape(16.dp),
                                border = BorderStroke(1.dp, Color(0xFF27303B))
                            ) {
                                Text(
                                    text = (albumData.genre),
                                    color = GreySubText,
                                    fontSize = 11.sp,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }

                if (albumData.description.isNotEmpty()) {
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 22.dp)
                        ) {
                            Text(
                                text = ("Deskripsi Album"),
                                color = Color.White,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(bottom = 6.dp)
                            )

                            Text(
                                text = (albumData.description),
                                color = GreySubText,
                                fontSize = 13.sp,
                                lineHeight = 19.sp,
                                maxLines = if (musicViewModel.isAlbumDescExpanded) Int.MAX_VALUE else 3,
                                overflow = TextOverflow.Ellipsis
                            )

                            Text(
                                text = (if (musicViewModel.isAlbumDescExpanded) "Tutup ringkasan" else "Baca selengkapnya"),
                                color = MusicGreen,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier
                                    .padding(top = 8.dp)
                                    .clickable { musicViewModel.toggleAlbumDescription() }
                            )
                        }
                    }
                }

                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.MusicNote,
                                contentDescription = "Tracks",
                                tint = MusicGreen,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = ("Daftar Lagu"),
                                color = Color.White,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Surface(
                            color = BadgeGreenBg,
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text(
                                text = (trackList.size.toString() + " Lagu"),
                                color = MusicGreen,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                }

                itemsIndexed(trackList) { index, trackItem ->
                    TrackRowItem(
                        orderIndex = index + 1,
                        trackItem = trackItem
                    )
                }
            }
        }
    }
}
