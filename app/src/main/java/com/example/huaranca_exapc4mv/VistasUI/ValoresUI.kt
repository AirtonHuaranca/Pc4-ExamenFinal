package com.example.huaranca_exapc4mv.VistasUI

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.huaranca_exapc4mv.ConexionFB.ConexionFB
import com.example.huaranca_exapc4mv.ModeloDT.Peliculas

@Composable
fun ValoresUI() {

    var listaPeliculas by remember { mutableStateOf<List<Peliculas>>(emptyList()) }
    var peli = Peliculas()
    val conexion = ConexionFB()

    LaunchedEffect(Unit) {
        conexion.listarPeliculas { listaPeliculas = it }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Películas y costos",
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn {
            items(listaPeliculas) { peli ->
                Text(text = "${peli.Titulo} - S/${peli.Costo}")
            }
        }
    }
}
