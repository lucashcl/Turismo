package br.lucashcl.turismo.core.utils

import com.google.android.gms.maps.model.LatLng
import java.lang.Math.toRadians
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.sqrt

fun LatLng.distance(other: LatLng): Double {
    val lat1 = this.latitude
    val lon1 = this.longitude
    val lat2 = other.latitude
    val lon2 = other.longitude

    val r = 6371000.0 // Earth's radius in meters

    val dLat = toRadians(lat2 - lat1)
    val dLon = toRadians(lon2 - lon1)
    val a =
        sin(dLat / 2).pow(2) + cos(toRadians(lat1)) * cos(toRadians(lat2)) * sin(dLon / 2).pow(2)
    val c = 2 * atan2(sqrt(a), sqrt(1 - a))

    return r * c
}