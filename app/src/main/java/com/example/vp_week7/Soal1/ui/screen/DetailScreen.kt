package com.example.vp_week7.Soal1.ui.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.vp_week7.Soal1.model.PokemonCard
import com.example.vp_week7.Soal1.ui.theme.BorderColor
import com.example.vp_week7.Soal1.ui.theme.CardColor
import com.example.vp_week7.Soal1.ui.theme.DarkBackground
import com.example.vp_week7.Soal1.ui.theme.GreyText
import com.example.vp_week7.Soal1.ui.theme.PokeRed
import com.example.vp_week7.Soal1.ui.theme.PriceGreen
import com.example.vp_week7.Soal1.ui.theme.PriceYellow
import com.example.vp_week7.Soal1.ui.widgets.DetailRowItem
import java.util.Locale

@Composable
fun DetailScreen(
    cardItem: PokemonCard,
    onDismiss: () -> Unit
) {
    val scrollState = rememberScrollState()
    val marketPriceText = String.format(Locale.US, "$%.2f", cardItem.marketPrice)
    val lowestPriceText = String.format(Locale.US, "$%.2f", cardItem.lowestPrice)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF432127),
                        DarkBackground,
                        DarkBackground
                    )
                )
            )
            .verticalScroll(scrollState)
            .padding(bottom = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .padding(top = 10.dp)
                .width(36.dp)
                .height(4.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(Color(0xFF6B5357))
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Surface(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .size(32.dp)
                    .clickable { onDismiss() },
                shape = CircleShape,
                color = Color(0xFF2B2229)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close",
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            AsyncImage(
                model = cardItem.largeImageUrl,
                contentDescription = cardItem.name,
                modifier = Modifier
                    .width(230.dp)
                    .height(320.dp)
                    .align(Alignment.Center)
                    .padding(top = 8.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Fit
            )
        }

        Text(
            text = (cardItem.name),
            color = Color.White,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 8.dp, start = 16.dp, end = 16.dp)
        )

        Text(
            text = (cardItem.setName),
            color = GreyText,
            fontSize = 14.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 4.dp, bottom = 16.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Card(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF15292B)),
                border = BorderStroke(1.dp, Color(0xFF214D43))
            ) {
                Column(
                    modifier = Modifier.padding(14.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            color = Color(0xFF1B3F37),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.size(28.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.TrendingUp,
                                    contentDescription = "Market Price",
                                    tint = PriceGreen,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                        Text(
                            text = ("Market Price"),
                            color = GreyText,
                            fontSize = 12.sp
                        )
                    }
                    Text(
                        text = (marketPriceText),
                        color = PriceGreen,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 10.dp)
                    )
                }
            }

            Card(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF22232A)),
                border = BorderStroke(1.dp, Color(0xFF473E2C))
            ) {
                Column(
                    modifier = Modifier.padding(14.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            color = Color(0xFF383224),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.size(28.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Default.LocalOffer,
                                    contentDescription = "Lowest Price",
                                    tint = PriceYellow,
                                    modifier = Modifier.size(15.dp)
                                )
                            }
                        }
                        Text(
                            text = ("Lowest Price"),
                            color = GreyText,
                            fontSize = 12.sp
                        )
                    }
                    Text(
                        text = (lowestPriceText),
                        color = PriceYellow,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 10.dp)
                    )
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 16.dp)
        ) {
            Text(
                text = ("Market Activity"),
                color = Color.White,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 10.dp)
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = CardColor),
                border = BorderStroke(1.dp, BorderColor)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    DetailRowItem(labelText = "Active Listings", valueText = cardItem.activeListings.toString())
                    HorizontalDivider(color = BorderColor, thickness = 1.dp)
                    DetailRowItem(labelText = "Verified Sellers", valueText = cardItem.verifiedSellers.toString())
                    HorizontalDivider(color = BorderColor, thickness = 1.dp)
                    DetailRowItem(labelText = "Primary Printing", valueText = cardItem.primaryPrinting)
                }
            }

            Text(
                text = ("Card Specifications"),
                color = Color.White,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 18.dp, bottom = 10.dp)
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = CardColor),
                border = BorderStroke(1.dp, BorderColor)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    DetailRowItem(labelText = "Card Number", valueText = cardItem.cardNumber)
                    HorizontalDivider(color = BorderColor, thickness = 1.dp)
                    DetailRowItem(labelText = "Rarity", valueText = cardItem.rarity)
                    HorizontalDivider(color = BorderColor, thickness = 1.dp)
                    DetailRowItem(labelText = "Type", valueText = cardItem.cardType)
                    HorizontalDivider(color = BorderColor, thickness = 1.dp)
                    DetailRowItem(labelText = "Illustrator", valueText = cardItem.illustrator)
                }
            }

            Button(
                onClick = { onDismiss() },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp)
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PokeRed)
            ) {
                Text(
                    text = ("Done"),
                    color = Color.White,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
