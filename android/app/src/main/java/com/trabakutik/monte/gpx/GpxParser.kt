package com.trabakutik.monte.gpx

import android.util.Xml
import com.trabakutik.navegacion.engine.Punto
import org.xmlpull.v1.XmlPullParser
import java.io.InputStream

// Lee solo lo que el motor necesita: la polilínea de puntos (trkpt, o si no
// hay, rtept). Ignora a propósito todo lo demás del GPX (nombres, tiempos,
// extensiones) — eso no afecta a la guía. XmlPullParser es del propio SDK de
// Android: streaming, sin librería de terceros.
object GpxParser {
    fun leePuntos(entrada: InputStream): List<Punto> {
        val parser = Xml.newPullParser()
        parser.setInput(entrada, null)

        val puntos = mutableListOf<Punto>()
        var dentroDePunto = false
        var lat = 0.0
        var lon = 0.0
        var leyendoElevacion = false
        var elevacionTexto: String? = null

        var evento = parser.eventType
        while (evento != XmlPullParser.END_DOCUMENT) {
            when (evento) {
                XmlPullParser.START_TAG -> when (parser.name) {
                    "trkpt", "rtept" -> {
                        dentroDePunto = true
                        lat = parser.getAttributeValue(null, "lat")?.toDoubleOrNull() ?: 0.0
                        lon = parser.getAttributeValue(null, "lon")?.toDoubleOrNull() ?: 0.0
                        elevacionTexto = null
                    }
                    "ele" -> if (dentroDePunto) leyendoElevacion = true
                }
                XmlPullParser.TEXT -> if (leyendoElevacion) elevacionTexto = parser.text
                XmlPullParser.END_TAG -> when (parser.name) {
                    "trkpt", "rtept" -> {
                        puntos.add(Punto(lat, lon, elevacionTexto?.toDoubleOrNull()))
                        dentroDePunto = false
                    }
                    "ele" -> leyendoElevacion = false
                }
            }
            evento = parser.next()
        }
        return puntos
    }
}
