package com.example.huaranca_exapc4mv.VistasUI

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.Send
import androidx.compose.material.icons.outlined.Done
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.huaranca_exapc4mv.Componentes.BotonGN
import com.example.huaranca_exapc4mv.Componentes.BotonIconoGN
import com.example.huaranca_exapc4mv.Componentes.CajaTextoGN
import com.example.huaranca_exapc4mv.Componentes.ColumnaGN
import com.example.huaranca_exapc4mv.Componentes.colorBoton
import com.example.huaranca_exapc4mv.Componentes.colorBotonLimpiar
import java.nio.file.attribute.GroupPrincipal

@Composable
fun ValidarUI(navegarPrincipal: () -> Unit, navegarInicio: () -> Unit) {

    var identificacion by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(text = "INGRESE CLAVE PARA CONTINUAR...")
        Spacer(modifier = Modifier.height(10.dp))

        CajaTextoGN(
            valor = identificacion,
            etiqueta = "Ingrese Codigo de Acceso"
        ) {
            identificacion = it
            error = ""
        }

        if (error.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = error,
                color = Color.Red,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            BotonGN(
                "Regresar", colorBoton,
                icono = Icons.Outlined.Done
            ) {
                navegarInicio()
            }

            BotonGN(
                "Aceptar", colorBoton,
                icono = Icons.Outlined.Done
            ) {

                // 🔐 VALIDACIÓN EXACTA
                if (identificacion == "72937904") {
                    navegarPrincipal()
                } else {
                    error = "Código incorrecto. Intente nuevamente."
                }
            }
        }
    }
}
