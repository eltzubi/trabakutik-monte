package com.trabakutik.monte.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

// El primer botón "fino": un anillo translúcido, sin relleno sólido ni
// icono de librería — solo un aro y un punto central. Centra el mapa en la
// posición GPS actual.
@Composable
fun BotonCentrar(modifier: Modifier = Modifier, alPulsar: () -> Unit) {
    Box(
        modifier = modifier
            .size(56.dp)
            .background(Color(0x99000000), CircleShape)
            .border(BorderStroke(1.dp, Color(0xFF00E5FF)), CircleShape)
            .clickable(onClick = alPulsar),
        contentAlignment = Alignment.Center,
    ) {
        Text("◎", color = Color(0xFF00E5FF))
    }
}
