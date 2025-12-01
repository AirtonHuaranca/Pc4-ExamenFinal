package com.example.huaranca_exapc4mv.TabsN

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Icon
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.huaranca_exapc4mv.Componentes.tabDegradado
import kotlinx.coroutines.launch

@Composable
fun TabsUI(modifier: Modifier) {
    val tabs=listOf(ElementoTabs.listadoTB, ElementoTabs.registroTB, ElementoTabs.valoresTB)
    val estadoPagina= rememberPagerState(pageCount = {tabs.size})
    Column(modifier = modifier) {
        eleTabs(tabs,estadoPagina)
        contenidoTabs(tabs,estadoPagina)
    }
}

@Composable
fun contenidoTabs(
    tabs: List<ElementoTabs>,
    estadoPagina: PagerState
) {
    HorizontalPager(state = estadoPagina){
        tabs[it].interfaz()
    }
}

@Composable
fun eleTabs(
    tabs: List<ElementoTabs>,
    estadoPagina: PagerState
) {
    val seleccion=estadoPagina.currentPage
    val rutina=rememberCoroutineScope()
    TabRow(selectedTabIndex = seleccion,
        containerColor = Color(0xFF85a6ca),
        contentColor = Color(0xFFdce1e5),
        indicator = { tabPositions ->
            TabRowDefaults.SecondaryIndicator(
                Modifier.tabIndicatorOffset(tabPositions[seleccion]).height(4.dp),
                color = Color(0xFF992fc4)
            )

        },
        modifier = Modifier.tabDegradado()) {
        tabs.forEachIndexed { index, elemento ->
            Tab(selected =seleccion==index ,onClick = {
                rutina.launch { estadoPagina.animateScrollToPage(index) }},
                text = { Text(text = elemento.titulo, fontWeight = FontWeight.Bold) },
                icon = { Icon(imageVector = elemento.icono, contentDescription = elemento.titulo) }
            )
        }
    }
}
