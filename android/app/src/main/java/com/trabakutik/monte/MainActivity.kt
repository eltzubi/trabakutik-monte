package com.trabakutik.monte

import android.Manifest
import android.content.pm.PackageManager
import android.location.Location
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.trabakutik.monte.gpx.GpxParser
import com.trabakutik.monte.ubicacion.ProveedorUbicacion
import com.trabakutik.monte.ui.BotonCentrar
import com.trabakutik.monte.ui.HudBasico
import com.trabakutik.monte.ui.MapaPantalla
import com.trabakutik.monte.ui.TemaMonte
import com.trabakutik.navegacion.engine.Punto
import org.maplibre.android.MapLibre
import org.maplibre.android.camera.CameraUpdateFactory
import org.maplibre.android.geometry.LatLng
import org.maplibre.android.maps.MapLibreMap

// Fase 1 del navegador de monte: mapa topográfico real (MapLibre +
// OpenTopoMap), posición GPS en vivo, la traza de un GPX de ejemplo
// dibujada, tema oscuro y los primeros botones finos. Todavía sin motor de
// guía conectado (eso es la Fase 2) ni selector de GPX real (SAF, también
// Fase 2): aquí se ve que el mapa y el GPS funcionan de verdad.
class MainActivity : ComponentActivity() {

    private lateinit var proveedorUbicacion: ProveedorUbicacion
    private var ubicacionActual by mutableStateOf<Location?>(null)
    private var mapaRef by mutableStateOf<MapLibreMap?>(null)

    private val pedirPermiso = registerForActivityResult(ActivityResultContracts.RequestPermission()) { concedido ->
        if (concedido) proveedorUbicacion.empieza { ubicacionActual = it }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        MapLibre.getInstance(this)
        proveedorUbicacion = ProveedorUbicacion(this)

        val trazaDeEjemplo: List<Punto> = assets.open("ejemplo.gpx").use { GpxParser.leePuntos(it) }

        setContent {
            TemaMonte {
                Surface {
                    Box(modifier = Modifier.fillMaxSize()) {
                        MapaPantalla(
                            modifier = Modifier.fillMaxSize(),
                            trazaDeEjemplo = trazaDeEjemplo,
                            alMapaListo = { mapaRef = it },
                        )
                        HudBasico(
                            ubicacion = ubicacionActual,
                            modifier = Modifier.align(Alignment.TopStart),
                        )
                        BotonCentrar(
                            modifier = Modifier.align(Alignment.BottomEnd).padding(24.dp),
                            alPulsar = { centraEnMi() },
                        )
                    }
                }
            }
        }

        if (checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            proveedorUbicacion.empieza { ubicacionActual = it }
        } else {
            pedirPermiso.launch(Manifest.permission.ACCESS_FINE_LOCATION)
        }
    }

    private fun centraEnMi() {
        val ubicacion = ubicacionActual ?: return
        mapaRef?.animateCamera(
            CameraUpdateFactory.newLatLng(LatLng(ubicacion.latitude, ubicacion.longitude)),
        )
    }

    override fun onDestroy() {
        proveedorUbicacion.para()
        super.onDestroy()
    }
}
