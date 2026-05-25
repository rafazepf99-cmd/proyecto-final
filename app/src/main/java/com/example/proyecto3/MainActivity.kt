package com.example.proyecto3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.proyecto3.navegation.AppNavigation // Importación corregida
import com.example.proyecto3.ui.theme.Proyecto3Theme
import com.example.proyecto3.viewmodel.MangaViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Proyecto3Theme {
                val viewModel: MangaViewModel = viewModel()
                AppNavigation(viewModel = viewModel)
            }
        }
    }
}