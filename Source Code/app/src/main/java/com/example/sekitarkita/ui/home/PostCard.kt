package com.example.sekitarkita.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sekitarkita.data.Post

private val Green = Color(0xFF176B4D)
private val LightGreen = Color(0xFFE8F4ED)

@Composable
fun PostCard(post: Post) {

    var liked by remember(post.id) {
        mutableStateOf(false)
    }

    var bookmarked by remember(post.id) {
        mutableStateOf(false)
    }

    var showComments by remember(post.id) {
        mutableStateOf(false)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 1.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(14.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(CircleShape)
                        .background(LightGreen),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = post.name.first().uppercase(),
                        color = Green,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                }

                Spacer(modifier = Modifier.width(10.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = post.name,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )

                    Text(
                        text = "Data simulasi • ${post.location}",
                        fontSize = 11.sp,
                        color = Color.Gray
                    )
                }

                Text(
                    text = post.category,
                    fontSize = 10.sp,
                    color = Green,
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(LightGreen)
                        .padding(
                            horizontal = 8.dp,
                            vertical = 6.dp
                        )
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(135.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFE8EDE9)),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("📷", fontSize = 32.sp)

                    Text(
                        text = "Foto belum ditambahkan",
                        color = Color.Gray,
                        fontSize = 11.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = post.title,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = post.description,
                fontSize = 13.sp,
                color = Color(0xFF4D554F),
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "⌖ ${post.location}",
                color = Green,
                fontSize = 12.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                TextButton(
                    onClick = { liked = !liked }
                ) {
                    Text(
                        text = if (liked) "♥ Disukai" else "♡ Suka",
                        color = if (liked) Green else Color.DarkGray,
                        fontSize = 12.sp
                    )
                }

                TextButton(
                    onClick = { showComments = !showComments }
                ) {
                    Text(
                        text = if (showComments) {
                            "Tutup komentar"
                        } else {
                            "Komentar"
                        },
                        color = Color.DarkGray,
                        fontSize = 12.sp
                    )
                }

                TextButton(
                    onClick = { bookmarked = !bookmarked }
                ) {
                    Text(
                        text = if (bookmarked) {
                            "▣ Tersimpan"
                        } else {
                            "Simpan"
                        },
                        color = if (bookmarked) Green else Color.DarkGray,
                        fontSize = 12.sp
                    )
                }
            }

            if (showComments) {
                Text(
                    text = "Fitur komentar akan dikembangkan pada tahap berikutnya.",
                    modifier = Modifier.padding(top = 4.dp),
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        }
    }
}