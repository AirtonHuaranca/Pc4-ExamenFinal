package com.example.huaranca_exapc4mv.Navegacion

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.huaranca_exapc4mv.VistasUI.ElementoUI
import com.example.huaranca_exapc4mv.VistasUI.InicioUI
import com.example.huaranca_exapc4mv.VistasUI.ListadoUI
import com.example.huaranca_exapc4mv.VistasUI.PrincipalUI
import com.example.huaranca_exapc4mv.VistasUI.ValidarUI

@Composable
fun ManejadorNavegacion() {

    val navcontrolador = rememberNavController()
    NavHost(navController = navcontrolador, startDestination = InicioGUI) {

        composable<InicioGUI> {
            //llamar a la UI Matriculas
            InicioUI(
                navegarValidar = {navcontrolador.navigate(ValidarGUI)}
            )
        }

        composable< ValidarGUI> {
            ValidarUI(
                navegarInicio = {navcontrolador.navigate(InicioGUI)},
                navegarPrincipal = {navcontrolador.navigate(PrincipalGUI)}
            )
        }

        composable<PrincipalGUI> {
            PrincipalUI(
                navegarInicio = {navcontrolador.navigate(InicioGUI)},
                navegarValidar = {navcontrolador.navigate(ValidarGUI)}
            )
        }

        composable<ElementoGUI> {
            ElementoUI(
                navegarListado = {navcontrolador.navigate(ListadoGUI)}
            )
        }

    }
}