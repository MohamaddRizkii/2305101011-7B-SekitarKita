package com.example.sekitarkita.ui.post

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Green = Color(0xFF176B4D)

@Composable
fun AddPostScreen(
    onPublish: (String, String, String, String) -> Unit,
    onCancel: () -> Unit
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Jalan Rusak") }
    var location by remember { mutableStateOf("") }

    val categories = listOf(
        "Jalan Rusak",
        "Penerangan Jalan",
        "Kemacetan",
        "Sampah",
        "Drainase",
        "Fasilitas Umum",
        "Lainnya"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F9F7))
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = "Buat Postingan",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Green
        )

        Text(
            text = "Bagikan informasi kondisi lingkungan di sekitarmu.",
            fontSize = 14.sp,
            color = Color.Gray
        )

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Judul informasi") },
            placeholder = { Text("Contoh: Jalan berlubang") },
            singleLine = true
        )

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Deskripsi") },
            placeholder = {
                Text("Jelaskan kondisi yang ditemukan...")
            },
            minLines = 3,
            maxLines = 5
        )

        Text(
            text = "Kategori",
            fontWeight = FontWeight.SemiBold
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            categories.chunked(2).forEach { rowCategories ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    rowCategories.forEach { item ->
                        val isSelected = category == item

                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .clickable {
                                    category = item
                                },
                            shape = RoundedCornerShape(12.dp),
                            color = if (isSelected) Green else Color.White
                        ) {
                            Text(
                                text = item,
                                modifier = Modifier.padding(
                                    horizontal = 8.dp,
                                    vertical = 12.dp
                                ),
                                color = if (isSelected) {
                                    Color.White
                                } else {
                                    Color.DarkGray
                                },
                                fontSize = 11.sp,
                                fontWeight = if (isSelected) {
                                    FontWeight.Bold
                                } else {
                                    FontWeight.Normal
                                }
                            )
                        }
                    }

                    if (rowCategories.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }

        OutlinedTextField(
            value = location,
            onValueChange = { location = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Alamat atau lokasi") },
            placeholder = {
                Text("Contoh: Magetan, Jawa Timur")
            },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(4.dp))

        Button(
            onClick = {
                onPublish(
                    title.trim(),
                    description.trim(),
                    category,
                    location.trim()
                )
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = title.isNotBlank() &&
                    description.isNotBlank() &&
                    location.isNotBlank()
        ) {
            Text("Publikasikan")
        }

        TextButton(
            onClick = onCancel,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Batal",
                color = Green
            )
        }
    }
}