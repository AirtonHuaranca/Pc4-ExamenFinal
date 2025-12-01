package com.example.huaranca_exapc4mv.Componentes

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Send
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.huaranca_exapc4mv.ModeloDT.Funciones
import com.example.huaranca_exapc4mv.ModeloDT.Peliculas
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter


//Controles genericos
//
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DatePickerDialogoGN(evento:(LocalDate?)->Unit) {
    val fechaInicial = LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()
    val estadoFecha= rememberDatePickerState(initialSelectedDateMillis = fechaInicial)
    val fechaSeleccionada = estadoFecha.selectedDateMillis
    val FechalocalDate = fechaSeleccionada?.let {
        Instant.ofEpochMilli(it).atZone(ZoneId.systemDefault()).toLocalDate()
    }
    var showDialog by remember { mutableStateOf(false) }
    if (showDialog){
        DatePickerDialog(onDismissRequest ={showDialog=false},
            confirmButton = {TextButton( onClick = {
                evento(FechalocalDate)
                showDialog=false}
            ) {Text("Aceptar") }},
            dismissButton = {TextButton( onClick = {showDialog=false}) {Text("Cancelar") }},
            content = {
                DatePicker(state = estadoFecha, title ={Text("Selecciona una fecha")})
            }
        )
    }
    OutlinedTextField(
        value = FechalocalDate?.format(DateTimeFormatter.
        ofPattern("dd/MM/yyyy")).toString(),
        onValueChange = {},
        label = { Text("Fecha Estreno") },
        readOnly = true,
        modifier = Modifier.bordeDegradado(),
        colors = cajaTextoGNColor(),
        trailingIcon = {
            BotonIconoGN(Icons.Default.DateRange,
                colorBotonLimpiar, onclick = {showDialog=true})
        }
    )
}

//ACTUAL
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DatePickerDialogoActual(evento:(LocalDate?)->Unit) {
    val fechaInicial = LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()
    val estadoFecha= rememberDatePickerState(initialSelectedDateMillis = fechaInicial)
    val fechaSeleccionada = estadoFecha.selectedDateMillis
    val FechalocalDate = fechaSeleccionada?.let {
        Instant.ofEpochMilli(it).atZone(ZoneId.systemDefault()).toLocalDate()
    }
    var showDialog by remember { mutableStateOf(false) }
    if (showDialog){
        DatePickerDialog(onDismissRequest ={showDialog=false},
            confirmButton = {TextButton( onClick = {
                evento(FechalocalDate)
                showDialog=false}
            ) {Text("Aceptar") }},
            dismissButton = {TextButton( onClick = {showDialog=false}) {Text("Cancelar") }},
            content = {
                DatePicker(state = estadoFecha, title ={Text("Selecciona una fecha")})
            }
        )
    }
    OutlinedTextField(
        value = FechalocalDate?.format(DateTimeFormatter.
        ofPattern("dd/MM/yyyy")).toString(),
        onValueChange = {},
        label = { Text("Fecha") },
        readOnly = true,
        modifier = Modifier.bordeDegradado(),
        colors = cajaTextoGNColor(),
    )
}

@Composable
fun BotonIconoGN(icono: ImageVector,color:Color,onclick:()->Unit) {
    IconButton(onClick = onclick,
        colors = IconButtonDefaults.iconButtonColors(containerColor = color)) {
        Icon(imageVector = icono, contentDescription = null)
    }
}

@Composable
fun ItemListaGN(elemento: Funciones, enviar:()->Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(2.dp).bordeDegradado(),
        colors = CardDefaults.cardColors( containerColor = Color.Transparent)
    ) {
        Row(
            modifier = Modifier.fillMaxSize()
                .padding(4.dp).fondoElementos(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.padding(5.dp)) {
                var pelicula = Peliculas()
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(text = "Presenta: ${pelicula.Titulo}")
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(text = "Fecha: ${elemento.Fecha}")
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(text = "Fecha Estreno: ${elemento.FechaEstreno}")
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(text = "Capacidad: ${elemento.Capacidad}")
                }
            }
            Column(modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.Center) {
                BotonIconoGN(icono = Icons.AutoMirrored.Outlined.Send,
                    color = colorBotonLimpiar, onclick = enviar
                )
            }
        }
    }
}

@Composable
fun ItemListaElementoGN(elemento: Funciones, enviar:()->Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(2.dp).bordeDegradado(),
        colors = CardDefaults.cardColors( containerColor = Color.Transparent)
    ) {
        Row(
            modifier = Modifier.fillMaxSize()
                .padding(4.dp).fondoElementos(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Column(modifier = Modifier.padding(5.dp)) {
                var pelicula = Peliculas()

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(text = "Presenta: ${pelicula.Titulo}")
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(text = "Autor: ${pelicula.Autor}")
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(text = "Categoria: ${pelicula.Categoria}")
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(text = "Sala: ${elemento.Sala}")
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(text = "Fecha: ${elemento.Fecha}")
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(text = "Fecha Devolucion: ${elemento.FechaEstreno}")
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(text = "Capacidad: ${elemento.Capacidad}")
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(text = "Estado: ${elemento.Estado}")
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(text = "Costo: ${pelicula.Costo}")
                }
            }
            Column(modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.Center) {
                BotonIconoGN(icono = Icons.AutoMirrored.Outlined.Send,
                    color = colorBotonLimpiar, onclick = enviar
                )
            }
        }
    }
}


@Composable
fun CajaTextoGN(valor:String,etiqueta:String,
                onvalue:(String)->Unit) {
    OutlinedTextField(value = valor, onValueChange = onvalue,
        label = { Text(text = etiqueta)  },
        singleLine = true, modifier = Modifier.bordeDegradado(),
        colors = cajaTextoGNColor()
    )
}

@Composable
fun BotonGN(texto:String,color: Color,icono: ImageVector,
            onclick:()->Unit) {
    Button(onClick =onclick,
        colors = ButtonDefaults.
        buttonColors(containerColor = color)) {
        Icon(imageVector = icono, contentDescription = null)
        Text(text = texto)
    }
}
//Contenedor generico - Column
@Composable
fun ColumnaGN(modifier: Modifier,
              contenido: @Composable ColumnScope.()->Unit) {
    Column(modifier=modifier
        .fillMaxSize()
        ,
        verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        content = contenido
    )
}

