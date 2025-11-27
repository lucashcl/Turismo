package br.lucashcl.turismo.core.data

import com.google.android.gms.maps.model.LatLng

data class TouristAttraction(
    val name: String,
    val location: LatLng,
    val rating: Float?,
    val photo: String?  // URI ou referência para fetchPhoto
)