package com.example.huaranca_exapc4mv

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.huaranca_exapc4mv.Navegacion.ManejadorNavegacion
import com.example.huaranca_exapc4mv.VistasUI.InicioUI
import com.example.huaranca_exapc4mv.VistasUI.ValidarUI
import com.example.huaranca_exapc4mv.ui.theme.HuarancaExaPC4MVTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HuarancaExaPC4MVTheme {
                ManejadorNavegacion()

            }
        }
    }
}
