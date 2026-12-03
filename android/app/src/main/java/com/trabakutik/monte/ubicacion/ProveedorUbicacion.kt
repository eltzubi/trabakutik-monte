package com.trabakutik.monte.ubicacion

import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationListener
import android.location.LocationManager

// Mismo patrón que GuiaService.kt en trabakutik-navegacion: LocationManager
// del sistema, sin Google Play Services. En la Fase 1 solo alimenta el
// punto en el mapa y el HUD — conectar esto con Guia() para avisar por voz
// es la Fase 2.
class ProveedorUbicacion(private val contexto: Context) {
    private var listener: LocationListener? = null

    fun empieza(alCambiar: (Location) -> Unit) {
        if (contexto.checkSelfPermission(android.Manifest.permission.ACCESS_FINE_LOCATION)
            != PackageManager.PERMISSION_GRANTED
        ) {
            return
        }
        val lm = contexto.getSystemService(Context.LOCATION_SERVICE) as LocationManager
        val nuevoListener = LocationListener { ubicacion -> alCambiar(ubicacion) }
        listener = nuevoListener
        lm.requestLocationUpdates(LocationManager.GPS_PROVIDER, 1000L, 0f, nuevoListener)
    }

    fun para() {
        listener?.let {
            val lm = contexto.getSystemService(Context.LOCATION_SERVICE) as LocationManager
            lm.removeUpdates(it)
        }
        listener = null
    }
}
