package com.example.huaranca_exapc4mv.TabsN


import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.List
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.huaranca_exapc4mv.VistasUI.ListadoUI
import com.example.huaranca_exapc4mv.VistasUI.RegistrosUI
import com.example.huaranca_exapc4mv.VistasUI.ValoresUI

sealed class ElementoTabs(
    var titulo:String,
    var icono: ImageVector,
    var interfaz: @Composable ()->Unit
) {
    object listadoTB: ElementoTabs("Listado",
        Icons.AutoMirrored.Outlined.List,
        { ListadoUI()})
    object registroTB: ElementoTabs("Registro",
        Icons.Filled.AccountBox,
        {RegistrosUI()})
    object valoresTB: ElementoTabs("Valores",
        Icons.Filled.CheckCircle,
        {ValoresUI()})
}

