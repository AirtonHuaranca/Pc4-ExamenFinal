package com.example.huaranca_exapc4mv.VistasUI


import android.app.AlertDialog
import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Done
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.huaranca_exapc4mv.Componentes.BotonGN
import com.example.huaranca_exapc4mv.Componentes.colorBoton
import com.example.huaranca_exapc4mv.Componentes.fondoDegradado
import com.example.huaranca_exapc4mv.Componentes.ColumnaGN
import com.example.huaranca_exapc4mv.Componentes.ItemListaGN
import com.example.huaranca_exapc4mv.ConexionFB.ConexionFB
import com.example.huaranca_exapc4mv.ModeloDT.Funciones
import com.example.huaranca_exapc4mv.ModeloDT.Peliculas


@Composable
fun ListadoUI() {
    //instancia el manejador RT
    val conexion = ConexionFB()
    val contexto = LocalContext.current
    var peliculasN by remember { mutableStateOf<Peliculas?>(null) }
    var funcionesN by remember { mutableStateOf<Funciones?>(null) }
    var listapeliculas by remember { mutableStateOf<List<Peliculas>>(emptyList()) }
    var listafunciones by remember { mutableStateOf<List<Funciones>>(emptyList()) }

    ColumnaGN(modifier = Modifier.fondoDegradado()) {
        Box {
            BotonGN(
                texto = "Leer Datos", color = colorBoton, icono = Icons.Outlined.Done
            ) {
                conexion.listarFunciones{ listafunciones = it }
                if (listafunciones.size > 0) {
                    Toast.makeText(
                        contexto, "Datos Leidos!!", Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        LazyColumn {
            items(listafunciones){
                ItemListaGN(elemento = it) {
                    conexion.obtenerFuncionesClave(it.IdPelicula){
                        funcionesN=it
                        AlertDialog.Builder(contexto)
                            .setTitle("Estudiante:${funcionesN?.Capacidad} ")
                            .setMessage("Nombre: ${funcionesN?.Fecha}\n")
                            .show()

                    }

                }
            }
        }
    }
}