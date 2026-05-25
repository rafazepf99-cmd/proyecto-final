package com.example.proyecto3.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.proyecto3.model.HistorialItem
import com.example.proyecto3.model.Manga

class MangaViewModel : ViewModel() {

    val mangas = mutableStateListOf(
        Manga(
            id = 1,
            titulo = "One Piece",
            autor = "Eiichiro Oda",
            genero = "Aventura",
            descripcion = "La historia de Luffy y los piratas del sombrero de paja.",
            capitulos = 1100,
            estado = "En emisión",
            imageUrl = "https://m.media-amazon.com/images/I/81M7-Mvv71L.jpg"
        ),
        Manga(
            id = 2,
            titulo = "Naruto",
            autor = "Masashi Kishimoto",
            genero = "Shonen",
            descripcion = "Naruto busca convertirse en Hokage.",
            capitulos = 700,
            estado = "Finalizado",
            imageUrl = "https://m.media-amazon.com/images/I/912x7SjH9iL.jpg"
        ),
        Manga(
            id = 3,
            titulo = "Attack on Titan",
            autor = "Hajime Isayama",
            genero = "Acción",
            descripcion = "La humanidad lucha contra los titanes.",
            capitulos = 139,
            estado = "Finalizado",
            imageUrl = "https://m.media-amazon.com/images/I/91S-yW77vGL.jpg"
        ),
        Manga(
            id = 4,
            titulo = "Dragon Ball",
            autor = "Akira Toriyama",
            genero = "Aventura",
            descripcion = "Las aventuras de Goku y las esferas del dragón.",
            capitulos = 519,
            estado = "Finalizado",
            imageUrl = "https://m.media-amazon.com/images/I/81zN49V5OML.jpg"
        ),
        Manga(
            id = 5,
            titulo = "Death Note",
            autor = "Tsugumi Ohba",
            genero = "Suspenso",
            descripcion = "Un cuaderno con poder de matar personas.",
            capitulos = 108,
            estado = "Finalizado",
            imageUrl = "https://m.media-amazon.com/images/I/817P-6f3U8L.jpg"
        )
    )

    val historial = mutableStateListOf<HistorialItem>()

    fun agregarManga(manga: Manga) {
        mangas.add(manga)
    }

    fun agregarAlHistorial(titulo: String) {
        historial.add(
            HistorialItem(
                titulo = titulo,
                accion = "Agregado recientemente"
            )
        )
    }

    fun obtenerManga(id: Int): Manga? {
        return mangas.find { it.id == id }
    }

    fun comprarManga(manga: Manga) {
        historial.add(
            HistorialItem(
                titulo = manga.titulo,
                accion = "Compraste este manga"
            )
        )
    }
}
