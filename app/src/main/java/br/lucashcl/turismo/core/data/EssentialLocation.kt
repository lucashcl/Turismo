package br.lucashcl.turismo.core.data

import com.google.android.gms.maps.model.LatLng

data class EssentialLocation(
    val name: String,
    val location: LatLng,
    val description: String? = "",
    val type: LocationType,
    val address: String?,
    val rating: Float?,
    val imageUrl: String? = null,
)