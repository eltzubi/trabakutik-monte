package com.trabakutik.monte.ui

import android.os.Bundle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import com.trabakutik.monte.mapa.CapaGpx
import com.trabakutik.monte.mapa.EstiloMapa
import com.trabakutik.navegacion.engine.Punto
import org.maplibre.android.camera.CameraPosition
import org.maplibre.android.geometry.LatLng
import org.maplibre.android.maps.MapLibreMap
import org.maplibre.android.maps.MapView
import org.maplibre.android.maps.Style

// El MapView de MapLibre es una View clásica de Android (no Compose): se
// integra vía AndroidView, reenviando el ciclo de vida de la Activity a
// mano, que es el patrón estándar para este caso.
@Composable
fun MapaPantalla(
    modifier: Modifier = Modifier,
    trazaDeEjemplo: List<Punto>,
    alMapaListo: (MapLibreMap) -> Unit = {},
) {
    val contexto = LocalContext.current
    val cicloDeVida = LocalLifecycleOwner.current.lifecycle
    val vistaDeMapa = remember { MapView(contexto) }

    DisposableEffect(cicloDeVida, vistaDeMapa) {
        val observador = LifecycleEventObserver { _, evento ->
            when (evento) {
                Lifecycle.Event.ON_CREATE -> vistaDeMapa.onCreate(Bundle())
                Lifecycle.Event.ON_START -> vistaDeMapa.onStart()
                Lifecycle.Event.ON_RESUME -> vistaDeMapa.onResume()
                Lifecycle.Event.ON_PAUSE -> vistaDeMapa.onPause()
                Lifecycle.Event.ON_STOP -> vistaDeMapa.onStop()
                Lifecycle.Event.ON_DESTROY -> vistaDeMapa.onDestroy()
                else -> {}
            }
        }
        cicloDeVida.addObserver(observador)
        onDispose { cicloDeVida.removeObserver(observador) }
    }

    AndroidView(
        modifier = modifier,
        factory = {
            vistaDeMapa.getMapAsync { mapa ->
                mapa.setStyle(EstiloMapa.construye(Style.Builder())) { estilo ->
                    EstiloMapa.activaTerreno(estilo)
                    if (trazaDeEjemplo.isNotEmpty()) {
                        CapaGpx.dibuja(estilo, trazaDeEjemplo)
                        val primero = trazaDeEjemplo.first()
                        mapa.cameraPosition = CameraPosition.Builder()
                            .target(LatLng(primero.lat, primero.lon))
                            .zoom(15.0)
                            // Inclinación de cámara: el "3D" visual de hoy,
                            // sin relieve DEM todavía (eso es la Fase 4).
                            .tilt(45.0)
                            .build()
                    }
                }
                alMapaListo(mapa)
            }
            vistaDeMapa
        },
    )
}
