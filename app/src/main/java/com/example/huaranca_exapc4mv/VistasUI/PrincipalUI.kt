package com.example.huaranca_exapc4mv.VistasUI


import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.huaranca_exapc4mv.Componentes.tituloDegradado
import com.example.huaranca_exapc4mv.TabsN.TabsUI

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrincipalUI(navegarInicio: () -> Unit,navegarValidar: () -> Unit) {
    Scaffold(topBar = {
        CenterAlignedTopAppBar(
            title = {
                Text(
                    text = "APP Registros", fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )
            },
            modifier = Modifier.tituloDegradado(),
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.Transparent
            )
        )
    }) { innerPadding ->

        TabsUI(modifier = Modifier.padding(innerPadding))
    }
}