package com.example.bastoninteligente.ui.item

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bastoninteligente.ui.navigation.NavigationDestination

object TableroLecturaDestination : NavigationDestination {
    override val ruta = "reading_board"
    override val tituloRecurso = "Tablero Interactivo"
}

@Composable
fun TableroLecturaScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding()
    ) {
        Text(
            text = "Tablero de Lectura",
            fontSize = 40.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(40.dp))
        Row(modifier = Modifier) {
            Componente("Ultrasónico", "15 cm", Modifier.weight(1f))
            Componente("PIR", "Movimiento detectado", Modifier.weight(1f))
        }
        Row(modifier = Modifier) {
            Componente("Zumbador", "Activado", Modifier.weight(1f))
            Componente("Vibración", "No Activado", Modifier.weight(1f))
        }
        Row(modifier = Modifier) {
            Componente("Bocina", "No mensaje", Modifier.weight(1f))
            Componente("Cámara", "Persona no detectada", Modifier.weight(1f))
        }
    }
}

@Composable
fun Componente(
    titulo: String,
    mensaje: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .padding(10.dp)
            .height(150.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFBB4430))
        ) {
            Text(
                text = titulo,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
            )
            Text(
                text = mensaje,
                fontSize = 25.sp,
                color = Color.White,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TableroLecturaPreview() {
    TableroLecturaScreen()
}