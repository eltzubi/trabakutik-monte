package com.trabakutik.monte.mapa

import com.trabakutik.monte.BuildConfig
import org.maplibre.android.maps.Style
import org.maplibre.android.style.layers.RasterLayer
import org.maplibre.android.style.sources.RasterDemSource
import org.maplibre.android.style.sources.RasterSource
import org.maplibre.android.style.sources.TileSet

// Fase 4: estilo topográfico vectorial de MapTiler (curvas de nivel reales,
// relieve con sombreado, y terreno 3D de verdad vía terrain-RGB) cuando hay
// clave de API — la de OpenTopoMap (Fase 1) queda como respaldo automático
// si no hay clave puesta (p.ej. en un build local sin el secreto de CI), sin
// que el build ni la app rompan por su ausencia.
//
// Por qué hacía falta cambiar esto y no quedarse con OpenTopoMap para
// siempre: sus condiciones de uso NO permiten guardar sus teselas para
// andar sin cobertura (lo aprendimos del propio trabakutik-gps-pruebas, que
// probó justo esto y lo quitó por esa razón). Un navegador de monte que no
// se puede guardar offline no cumple su propio objetivo. MapTiler, con
// clave de API, sí permite ese uso.
object EstiloMapa {
    private const val ID_FUENTE_DEM = "maptiler-terreno"
    private const val ID_FUENTE_OPENTOPO = "opentopomap"
    private const val ID_CAPA_OPENTOPO = "opentopomap-capa"
    private const val ESTILO_BASE_JSON = """{"version":8,"sources":{},"layers":[]}"""

    private fun tieneClaveMapTiler() = BuildConfig.MAPTILER_KEY.isNotBlank()

    fun construye(builder: Style.Builder): Style.Builder {
        return if (tieneClaveMapTiler()) conMapTiler(builder) else conOpenTopoMap(builder)
    }

    // Activa el relieve 3D de verdad (exagerado x1.5) sobre la fuente DEM ya
    // añadida — solo tiene sentido con MapTiler (OpenTopoMap no trae datos
    // de elevación). Se llama aparte, una vez el estilo ya está puesto.
    fun activaTerreno(estilo: Style) {
        if (!tieneClaveMapTiler()) return
        estilo.setTerrain(org.maplibre.android.style.sources.Terrain(ID_FUENTE_DEM, 1.5f))
    }

    private fun conMapTiler(builder: Style.Builder): Style.Builder {
        val clave = BuildConfig.MAPTILER_KEY
        return builder
            .fromUri("https://api.maptiler.com/maps/outdoor-v2/style.json?key=$clave")
            .withSource(
                RasterDemSource(
                    ID_FUENTE_DEM,
                    TileSet(
                        "2.1.0",
                        "https://api.maptiler.com/tiles/terrain-rgb-v2/{z}/{x}/{y}.webp?key=$clave",
                    ).apply {
                        minZoom = 0f
                        maxZoom = 14f
                        attribution = "© MapTiler © OpenStreetMap contributors"
                    },
                    256,
                ),
            )
    }

    private fun conOpenTopoMap(builder: Style.Builder): Style.Builder {
        val tileSet = TileSet(
            "2.1.0",
            "https://a.tile.opentopomap.org/{z}/{x}/{y}.png",
            "https://b.tile.opentopomap.org/{z}/{x}/{y}.png",
            "https://c.tile.opentopomap.org/{z}/{x}/{y}.png",
        ).apply {
            minZoom = 0f
            maxZoom = 17f
            // Atribución obligatoria por la política de uso de OpenTopoMap.
            // OJO: sus condiciones no permiten guardar las teselas para
            // andar sin cobertura — solo vale como respaldo de desarrollo,
            // nunca como fondo real de la Fase 5 (offline).
            attribution = "© OpenStreetMap contributors, SRTM | © OpenTopoMap (CC-BY-SA)"
        }
        return builder
            .fromJson(ESTILO_BASE_JSON)
            .withSource(RasterSource(ID_FUENTE_OPENTOPO, tileSet, 256))
            .withLayer(RasterLayer(ID_CAPA_OPENTOPO, ID_FUENTE_OPENTOPO))
    }
}
