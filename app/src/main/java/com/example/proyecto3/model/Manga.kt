package com.example.proyecto3.model

data class Manga(
    val id: Int,
    val titulo: String,
    val autor: String,
    val genero: String,
    val descripcion: String,
    val capitulos: Int,
    val estado: String,
    val imageUrl: String
)
