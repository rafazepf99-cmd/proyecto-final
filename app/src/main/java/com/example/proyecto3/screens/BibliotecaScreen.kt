package com.example.proyecto3.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.proyecto3.components.MangaCard
import com.example.proyecto3.ui.theme.*
import com.example.proyecto3.viewmodel.MangaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BibliotecaScreen(
    navController: NavController,
    viewModel: MangaViewModel
) {
    val mangas = viewModel.mangas
    var categoriaSeleccionada by remember { mutableStateOf("Todo") }
    var textoBusqueda by remember { mutableStateOf("") }

    val mangasFiltrados = mangas.filter { manga ->
        val coincideNombre = manga.titulo.contains(textoBusqueda, ignoreCase = true)
        val coincideCategoria = categoriaSeleccionada == "Todo" ||
                manga.genero.contains(categoriaSeleccionada, ignoreCase = true)
        coincideNombre && coincideCategoria
    }

    Scaffold(
        containerColor = Fondo,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "AnimeZone",
                        color = TextoBlanco,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 26.sp
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Fondo)
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate("registro") },
                containerColor = Azul,
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Agregar Manga", tint = TextoBlanco)
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Fondo)
        ) {
            // Banner
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .padding(16.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color(0xFF6A11CB), Color(0xFF2575FC))
                            )
                        )
                ) {
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(20.dp)
                    ) {
                        Text(
                            text = "Solo Leveling",
                            color = Color.White,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "¡Tendencia esta semana! 🔥",
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    }
                }
            }

            // Buscador
            item {
                OutlinedTextField(
                    value = textoBusqueda,
                    onValueChange = { textoBusqueda = it },
                    placeholder = { Text("Buscar manga...", color = Color.Gray) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    shape = RoundedCornerShape(16.dp),
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = Color.Gray) },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = CardColor,
                        unfocusedContainerColor = CardColor,
                        focusedBorderColor = Azul,
                        unfocusedBorderColor = Color.Transparent,
                        focusedTextColor = TextoBlanco,
                        unfocusedTextColor = TextoBlanco
                    )
                )
            }

            // Categorías
            item {
                Text(
                    text = "Categorías",
                    color = TextoBlanco,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(16.dp)
                )

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.padding(bottom = 16.dp)
                ) {
                    val categorias = listOf("Todo", "Acción", "Aventura", "Shonen", "Suspenso")
                    items(categorias) { cat ->
                        FilterChip(
                            selected = categoriaSeleccionada == cat,
                            onClick = { categoriaSeleccionada = cat },
                            label = { Text(cat) },
                            colors = FilterChipDefaults.filterChipColors(
                                labelColor = TextoGris,
                                selectedLabelColor = TextoBlanco,
                                selectedContainerColor = Azul,
                                containerColor = CardColor
                            ),
                            border = null,
                            shape = RoundedCornerShape(12.dp)
                        )
                    }
                }
            }

            // Lista
            if (mangasFiltrados.isEmpty()) {
                item {
                    Box(Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                        Text("No se encontraron resultados", color = TextoGris)
                    }
                }
            } else {
                items(mangasFiltrados) { manga ->
                    MangaCard(
                        manga = manga,
                        onClick = { navController.navigate("detalle/${manga.id}") }
                    )
                }
            }
            item { Spacer(modifier = Modifier.height(20.dp)) }
        }
    }
}
