package com.example.bastoninteligente.ui.item

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bastoninteligente.ui.navigation.NavigationDestination

object TableroInteractivoDestination : NavigationDestination {
    override val ruta = "interactive_board"
    override val tituloRecurso = "Tablero Interactivo"
}

@Composable
fun TableroInteractivoScreen(modifier: Modifier = Modifier) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding()
    ) {
        Text(
            text = "Tablero Interactivo",
            fontSize = 40.sp,
        )
        Spacer(modifier = Modifier.height(60.dp))
        ComponenteInteractivo("Zumbador")
        Spacer(modifier = Modifier.height(40.dp))
        ComponenteInteractivo("Bocina")
    }
}

@Composable
fun ComponenteInteractivo(
    nombreComponente: String,
    modifier: Modifier = Modifier
) {
    Card(
        border = BorderStroke(2.dp, Color.Black),
        modifier = modifier
            .width(220.dp)
            .height(150.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
        ) {
            Text(
                text = nombreComponente,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Red
            )
            Spacer(modifier = Modifier.height(30.dp))
            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Blue)
            ) {
                Text(
                    text = "Activar",
                    fontSize = 25.sp
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TableroInteractivoPreview() {
    TableroInteractivoScreen()
}