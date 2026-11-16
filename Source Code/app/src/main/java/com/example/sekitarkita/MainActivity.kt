package com.example.sekitarkita

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.sekitarkita.data.Post
import com.example.sekitarkita.data.samplePosts
import com.example.sekitarkita.ui.OtherPage
import com.example.sekitarkita.ui.components.BottomNavigation
import com.example.sekitarkita.ui.home.HomeScreen
import com.example.sekitarkita.ui.post.AddPostScreen
import com.example.sekitarkita.ui.theme.SekitarKitaTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            SekitarKitaTheme {
                SekitarKitaApp()
            }
        }
    }
}

@androidx.compose.runtime.Composable
fun SekitarKitaApp() {

    var searchQuery by remember {
        mutableStateOf("")
    }

    var selectedCategory by remember {
        mutableStateOf("Semua")
    }

    var selectedPage by remember {
        mutableStateOf("Beranda")
    }

    val posts = remember {
        mutableStateListOf<Post>().apply {
            addAll(samplePosts)
        }
    }

    val categories = listOf(
        "Semua",
        "Jalan Rusak",
        "Penerangan Jalan",
        "Sampah",
        "Drainase",
        "Kemacetan",
        "Fasilitas Umum",
        "Lainnya"
    )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            BottomNavigation(
                selectedPage = selectedPage,
                onPageSelected = {
                    selectedPage = it
                }
            )
        }
    ) { innerPadding ->

        when (selectedPage) {

            "Beranda" -> {
                HomeScreen(
                    posts = posts,
                    searchQuery = searchQuery,
                    onSearchChange = {
                        searchQuery = it
                    },
                    categories = categories,
                    selectedCategory = selectedCategory,
                    onCategorySelected = {
                        selectedCategory = it
                    },
                    modifier = Modifier.padding(innerPadding)
                )
            }

            "Tambah" -> {
                AddPostScreen(
                    onPublish = { title, description, category, location ->

                        val newId =
                            (posts.maxOfOrNull { it.id } ?: 0) + 1

                        posts.add(
                            0,
                            Post(
                                id = newId,
                                name = "Pengguna Lokal",
                                location = location,
                                category = category,
                                title = title,
                                description = description,
                                likes = 0
                            )
                        )

                        selectedCategory = "Semua"
                        searchQuery = ""
                        selectedPage = "Beranda"
                    },
                    onCancel = {
                        selectedPage = "Beranda"
                    }
                )
            }

            else -> {
                OtherPage(
                    page = selectedPage,
                    onBack = {
                        selectedPage = "Beranda"
                    }
                )
            }
        }
    }
}