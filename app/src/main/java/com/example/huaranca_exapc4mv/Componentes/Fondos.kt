package com.example.huaranca_exapc4mv.Componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp

// =========================
// 🎨 COLORES PRINCIPALES
// =========================

// Botones
val colorBoton = Color(0xFF0078D7)        // Azul profesional (acción principal)
val colorText = Color(0xFF000000) // Rojo oscuro (cancelar / eliminar)
val colorBotonLimpiar = Color(0xFF616161)  // Gris oscuro metálico (limpiar / neutro)

// =========================
// 🌈 DEGRADADOS
// =========================

// Degradado de elementos (paneles / campos)
val degradadoElemento = listOf(
    Color(0xFF1E88E5),  // Gris claro aluminio
    Color(0xFF0D47A1)
)

// Fondo general
val degradadoFondo = listOf(
    Color(0xFFF2F4F7),  // Gris muy claro
    Color(0xFFE0E6EB)
)

// Bordes con tono metálico-azulado
val degradadoBorde = listOf(
    Color(0xFF1E88E5),  // Azul vivo
    Color(0xFF0D47A1)   // Azul profundo
)

// Títulos con energía automotriz
val degradadoTitulo = listOf(
    Color(0xFF2196F3),  // Azul moderno
    Color(0xFF0D47A1)   // Azul oscuro
)

// Tabs / pestañas
val degradadoTab = listOf(
    Color(0xFF1976D2),  // Azul medio
    Color(0xFF42A5F5)   // Azul claro brillante
)

// Título de interfaz (barra superior o sección destacada)
val degTituloUI = listOf(
    Color(0xFF0D47A1),
    Color(0xFF1976D2)
)

// Funciones de extensión
fun Modifier.fondoElementos() =
    this.background(Brush.linearGradient(degradadoElemento))

fun Modifier.fondoDegradado() =
    this.background(Brush.linearGradient(degradadoFondo))

fun Modifier.bordeDegradado() =
    this.border(
        2.dp, Brush.linearGradient(degradadoBorde),
        shape = RoundedCornerShape(8.dp)
    )

fun Modifier.tituloDegradado() =
    this.background(
        Brush.verticalGradient(degradadoTitulo),
        shape = RoundedCornerShape(0.dp)
    )

fun Modifier.tituloDegUI() =
    this.background(
        Brush.verticalGradient(degTituloUI),
        shape = RoundedCornerShape(0.dp)
    )

fun Modifier.tabDegradado() =
    this.background(
        Brush.verticalGradient(degradadoTab),
        shape = RoundedCornerShape(0.dp)
    )

@Composable
fun cajaTextoGNColor() = TextFieldDefaults.colors(
    focusedContainerColor = Color.Transparent,
    unfocusedContainerColor = Color.Transparent,
    focusedIndicatorColor = Color(0xFF1E88E5), // Azul activo
    unfocusedIndicatorColor = Color(0xFF90A4AE), // Gris suave
    cursorColor = Color(0xFF0D47A1),
    focusedLabelColor = Color(0xFF0D47A1),
    focusedTextColor = Color.Black,
    unfocusedTextColor = Color.Black
)
