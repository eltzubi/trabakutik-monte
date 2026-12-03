package com.trabakutik.monte.mapa

import com.trabakutik.navegacion.engine.Punto
import org.maplibre.android.maps.Style
import org.maplibre.android.style.layers.LineLayer
import org.maplibre.android.style.layers.PropertyFactory
import org.maplibre.android.style.sources.GeoJsonSource

// Dibuja una traza (lista de Punto, la misma forma que usa el motor) como
// línea sobre el mapa. Se construye el GeoJSON a mano con un texto simple
// en vez de añadir la librería de modelos GeoJSON de MapLibre: una
// polilínea no necesita más que esto, y evita una dependencia de más.
object CapaGpx {
    private const val ID_FUENTE = "traza-gpx"
    private const val ID_CAPA = "traza-gpx-capa"

    fun dibuja(estilo: Style, puntos: List<Punto>) {
        if (puntos.size < 2) return
        val coordenadas = puntos.joinToString(",") { "[${it.lon},${it.lat}]" }
        val geoJson = """{"type":"Feature","properties":{},"geometry":{"type":"LineString","coordinates":[$coordenadas]}}"""
        estilo.addSource(GeoJsonSource(ID_FUENTE, geoJson))
        estilo.addLayer(
            LineLayer(ID_CAPA, ID_FUENTE).withProperties(
                PropertyFactory.lineColor("#FF5A3C"),
                PropertyFactory.lineWidth(4f),
            ),
        )
    }
}
