package com.example.huaranca_exapc4mv.VistasUI

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.huaranca_exapc4mv.Componentes.BotonGN
import com.example.huaranca_exapc4mv.Componentes.ColumnaGN
import com.example.huaranca_exapc4mv.Componentes.bordeDegradado
import com.example.huaranca_exapc4mv.Componentes.colorBoton
import com.example.huaranca_exapc4mv.Componentes.fondoDegradado
import net.datafaker.Faker


@Composable
fun InicioUI(navegarValidar:()->Unit) {
    ColumnaGN(modifier = Modifier.systemBarsPadding().fondoDegradado()
    ) {
        Column(modifier = Modifier.fillMaxSize(),verticalArrangement =  Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally) {
            AsyncImage(model = Faker().internet().image(),
                contentDescription = null,
                modifier = Modifier.clip(CircleShape).height(180.dp)
                    .bordeDegradado()
            )
            Text(text = "APP RT", fontSize = 25.sp)
            BotonGN(
                "Acceder", colorBoton,
                Icons.Filled.PlayArrow
            ) {
                navegarValidar()
            }
        }


    }
}