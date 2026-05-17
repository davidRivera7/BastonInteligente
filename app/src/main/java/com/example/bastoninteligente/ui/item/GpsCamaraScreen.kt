package com.example.bastoninteligente.ui.item

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.bastoninteligente.ui.navigation.NavigationDestination

object GpsCamaraDestination : NavigationDestination {
    override val ruta = "gps_camara"
    override val tituloRecurso = "GPS Y Cámara"
}

@Composable
fun GpsCamaraScreen() {

}

@Preview(showBackground = true)
@Composable
fun GpsCamaraPreview() {
    GpsCamaraScreen()
}