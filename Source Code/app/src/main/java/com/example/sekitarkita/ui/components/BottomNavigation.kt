package com.example.sekitarkita.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Green = Color(0xFF176B4D)

@Composable
fun BottomNavigation(
    selectedPage: String,
    onPageSelected: (String) -> Unit
) {
    val pages = listOf(
        "Beranda" to "⌂",
        "Cari" to "⌕",
        "Tambah" to "+",
        "Tersimpan" to "▣",
        "Profil" to "☺"
    )

    Surface(
        color = Color.White,
        shadowElevation = 8.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            pages.forEach { (page, symbol) ->
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .clickable {
                            onPageSelected(page)
                        }
                        .padding(vertical = 5.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = symbol,
                        fontSize = 23.sp,
                        color = if (selectedPage == page) {
                            Green
                        } else {
                            Color.Gray
                        }
                    )

                    Text(
                        text = page,
                        fontSize = 9.sp,
                        color = if (selectedPage == page) {
                            Green
                        } else {
                            Color.Gray
                        },
                        fontWeight = if (selectedPage == page) {
                            FontWeight.Bold
                        } else {
                            FontWeight.Normal
                        }
                    )
                }
            }
        }
    }
}