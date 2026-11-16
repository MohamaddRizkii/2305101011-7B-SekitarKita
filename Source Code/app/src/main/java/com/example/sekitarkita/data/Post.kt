package com.example.sekitarkita.data

data class Post(
    val id: Int,
    val name: String,
    val location: String,
    val category: String,
    val title: String,
    val description: String,
    val likes: Int
)
