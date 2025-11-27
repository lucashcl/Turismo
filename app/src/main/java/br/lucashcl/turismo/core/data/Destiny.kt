package br.lucashcl.turismo.core.data

import com.google.android.gms.maps.model.LatLng

data class Destiny(
    val name: String,
    val imageUrl: String,
    val location: LatLng
)
