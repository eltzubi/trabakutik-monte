package com.trabakutik.monte.mapa

import org.maplibre.android.maps.Style
import org.maplibre.android.style.layers.RasterLayer
import org.maplibre.android.style.sources.RasterSource
import org.maplibre.android.style.sources.TileSet

// OpenTopoMap: ráster con curvas de nivel y relieve ya dibujados, sin
// necesitar cuenta ni clave de API — por eso es la base de hoy, y cumple
// "que valga para monte" desde el primer APK. El estilo vectorial con
// terreno 3D real (MapTiler, con clave de API del autor) llega en una fase
// posterior: solo este objeto cambiará para traerlo, nada más del resto de
// la app depende de cuál de los dos esté activo.
object EstiloMapa {
    private const val ID_FUENTE = "opentopomap"
    private const val ID_CAPA = "opentopomap-capa"
    private const val ESTILO_BASE_JSON = """{"version":8,"sources":{},"layers":[]}"""

    fun construye(builder: Style.Builder): Style.Builder {
        val tileSet = TileSet(
            "2.1.0",
            "https://a.tile.opentopomap.org/{z}/{x}/{y}.png",
            "https://b.tile.opentopomap.org/{z}/{x}/{y}.png",
            "https://c.tile.opentopomap.org/{z}/{x}/{y}.png",
        ).apply {
            minZoom = 0f
            maxZoom = 17f
            // Atribución obligatoria por la política de uso de OpenTopoMap.
            attribution = "© OpenStreetMap contributors, SRTM | © OpenTopoMap (CC-BY-SA)"
        }
        return builder
            .fromJson(ESTILO_BASE_JSON)
            .withSource(RasterSource(ID_FUENTE, tileSet, 256))
            .withLayer(RasterLayer(ID_CAPA, ID_FUENTE))
    }
}
