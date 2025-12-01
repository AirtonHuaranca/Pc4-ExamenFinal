package com.example.huaranca_exapc4mv.VistasUI



import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Clear
import androidx.compose.material.icons.outlined.Done
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedCard
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.huaranca_exapc4mv.Componentes.BotonGN
import com.example.huaranca_exapc4mv.Componentes.CajaTextoGN
import com.example.huaranca_exapc4mv.Componentes.ColumnaGN
import com.example.huaranca_exapc4mv.Componentes.DatePickerDialogoActual
import com.example.huaranca_exapc4mv.Componentes.DatePickerDialogoGN
import com.example.huaranca_exapc4mv.Componentes.bordeDegradado
import com.example.huaranca_exapc4mv.Componentes.colorBoton
import com.example.huaranca_exapc4mv.Componentes.colorBotonLimpiar
import com.example.huaranca_exapc4mv.Componentes.colorText
import com.example.huaranca_exapc4mv.Componentes.fondoDegradado
import com.example.huaranca_exapc4mv.Componentes.tituloDegUI
import com.example.huaranca_exapc4mv.ConexionFB.ConexionFB
import com.example.huaranca_exapc4mv.ModeloDT.Funciones
import com.example.huaranca_exapc4mv.ModeloDT.Peliculas
import net.datafaker.Faker
import java.time.LocalDate
import kotlin.math.cos


@Composable
fun RegistrosUI() {
    //intancia de Firebas Database RT
    val conexion= ConexionFB()

    //variables de auto
    var autor by remember { mutableStateOf("") }
    var titulo by remember { mutableStateOf("") }
    var categoria by remember { mutableStateOf("") }
    var costo by remember { mutableStateOf("") }

    //variables de cliente
    var sala by remember { mutableStateOf("") }
    var fecha by remember { mutableStateOf<LocalDate?>(LocalDate.now()) }
    var fechaEstreno by remember { mutableStateOf<LocalDate?>(LocalDate.now()) }
    var capacidad by remember { mutableStateOf("") }
    var estado by remember { mutableStateOf("") }

    val contexto = LocalContext.current

    ColumnaGN(modifier = Modifier.fondoDegradado().padding(5.dp)) {
        Box(
            modifier = Modifier.fillMaxWidth().tituloDegUI()
                .height(40.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Datos de Funcion", fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
        OutlinedCard(
            modifier = Modifier.height(800.dp)
                .padding(8.dp).bordeDegradado().verticalScroll(rememberScrollState()),
            colors = CardDefaults.cardColors(containerColor = Color.Transparent),
            shape = RoundedCornerShape(10.dp)
        ) {
            ColumnaGN(modifier = Modifier.padding(10.dp)) {
                Text("Datos de la Pelicula", modifier = Modifier.padding(top = 10.dp, bottom = 10.dp),
                    colorText)

                CajaTextoGN(valor = autor, etiqueta = "Autor") {
                    autor = it
                }
                CajaTextoGN(valor = titulo, etiqueta = "Titulo") {
                    titulo = it
                }
                CajaTextoGN(valor = categoria, etiqueta = "Categoria") {
                    categoria = it
                }

                // 🔹 Costo: al escribir, calcula impuesto y total
                CajaTextoGN(valor = costo, etiqueta = "Costo") {
                    costo = it
                }

                Text("Datos de la Funcion", modifier = Modifier.padding(top = 10.dp, bottom = 10.dp),
                    colorText
                )

                CajaTextoGN(valor = sala, etiqueta = "Sala") {
                    sala = it
                }

                // (Evita duplicar el campo Cliente)
                DatePickerDialogoActual(evento = { fecha = it })
                DatePickerDialogoGN(evento = { fechaEstreno = it })

                CajaTextoGN(valor = capacidad, etiqueta = "Capacidad") {
                    capacidad = it
                }

                CajaTextoGN(valor = estado, etiqueta = "Estado") {
                    estado = it
                }

                Row(
                    modifier = Modifier
                        .padding(10.dp)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    BotonGN(
                        "Limpiar", colorBotonLimpiar,
                        icono = Icons.Outlined.Clear
                    ) {
                        autor = ""
                        titulo = ""
                        categoria = ""
                        costo = ""
                        sala = ""
                        categoria = ""
                        estado = ""
                        fecha = LocalDate.now()
                        fechaEstreno = LocalDate.now()
                    }

                    BotonGN(
                        "Aceptar", colorBoton,
                        icono = Icons.Outlined.Done
                    ) {
                        //Guardar los datos en Firebase RT
                        if (autor.isNotEmpty() && titulo.isNotEmpty() &&
                            categoria.isNotEmpty() && costo.isNotEmpty() && sala.isNotEmpty()
                        ) {
                            val datoFaker = Faker()
                            val avatar = datoFaker.avatar().image()

                            val peliculas = Peliculas(
                                Autor = autor,
                                Titulo = titulo,
                                Categoria = categoria,
                                Costo = costo
                            )

                            conexion.guardarPelicula(peliculas) { idpeliculas ->
                                if (idpeliculas != null) {
                                    val funciones = Funciones(
                                        IdPelicula = idpeliculas,
                                        Sala = sala,
                                        Fecha = fecha.toString(),
                                        FechaEstreno = fechaEstreno.toString(),
                                        Capacidad = capacidad,
                                        Estado = estado
                                    )

                                    conexion.guardarFunciones(funciones) { completado ->
                                        Toast.makeText(
                                            contexto,
                                            "¡FUNCION REGISTRADA!",
                                            Toast.LENGTH_SHORT
                                        ).show()

                                        autor = ""
                                        titulo = ""
                                        categoria = ""
                                        costo = ""
                                        sala = ""
                                        capacidad = ""
                                        estado = ""
                                        fecha = LocalDate.now()
                                        fechaEstreno = LocalDate.now()
                                    }
                                }
                            }

                        } else {
                            Toast.makeText(
                                contexto,
                                "¡Faltan Datos!",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                }
            }

        }
    }
}