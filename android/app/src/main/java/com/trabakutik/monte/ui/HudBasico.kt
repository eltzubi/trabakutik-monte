package com.trabakutik.monte.ui

import android.location.Location
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

// El HUD de datos "de todo tipo" empieza aquí, mínimo: posición, precisión,
// velocidad. El resto (altitud, distancia, ETA, batería, próxima
// indicación) llega en la Fase 3, una vez el motor esté conectado.
@Composable
fun HudBasico(ubicacion: Location?, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .padding(16.dp)
            .background(Color(0xCC11161D))
            .padding(12.dp),
    ) {
        val texto = if (ubicacion != null) {
            "Lat %.5f   Lon %.5f\nPrecisión %.0f m   Vel %.1f m/s".format(
                ubicacion.latitude, ubicacion.longitude, ubicacion.accuracy, ubicacion.speed,
            )
        } else {
            "Esperando señal de GPS…"
        }
        Text(text = texto, color = Color(0xFFE0F7FA), style = MaterialTheme.typography.bodyMedium)
    }
}
