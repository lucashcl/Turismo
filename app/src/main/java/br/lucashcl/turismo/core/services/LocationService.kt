package br.lucashcl.turismo.core.services

import br.lucashcl.turismo.BuildConfig
import br.lucashcl.turismo.core.data.EssentialLocation
import br.lucashcl.turismo.core.data.LocationType
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.maps.model.LatLng
import com.google.android.libraries.places.api.model.CircularBounds
import com.google.android.libraries.places.api.model.Place
import com.google.android.libraries.places.api.net.PlacesClient
import com.google.android.libraries.places.api.net.SearchNearbyRequest
import com.google.android.libraries.places.api.net.SearchNearbyResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext

class LocationService(
    private val placesClient: PlacesClient,
    private val locationClient: FusedLocationProviderClient
) {
    private val apikey = BuildConfig.MAPS_API_KEY
    suspend fun searchLocation(location: LatLng, type: LocationType, radius: Int = 1000) =
        withContext(
            Dispatchers.IO
        ) {
            val bounds = CircularBounds.newInstance(location, radius.toDouble())
            val placeFields = listOf(
                Place.Field.ID,
                Place.Field.DISPLAY_NAME,
                Place.Field.LOCATION,
                Place.Field.TYPES,
                Place.Field.FORMATTED_ADDRESS,
                Place.Field.RATING,
                Place.Field.PHOTO_METADATAS,
                Place.Field.EDITORIAL_SUMMARY
            )

            val request = SearchNearbyRequest.builder(bounds, placeFields)
                .setIncludedTypes(
                    when (type) {
                        LocationType.Hotel -> listOf(
                            "bed_and_breakfast",
                            "budget_japanese_inn",
                            "campground",
                            "camping_cabin",
                            "cottage",
                            "extended_stay_hotel",
                            "farmstay",
                            "guest_house",
                            "hostel",
                            "hotel",
                            "inn",
                            "japanese_inn",
                            "lodging",
                            "mobile_home_park",
                            "motel",
                            "private_guest_room",
                            "resort_hotel",
                            "rv_park"
                        )

                        LocationType.Attraction -> listOf(
                            // Shopping
                            "shopping_mall",
                            // Historical and Cultural Sites
                            "historical_place",
                            "historical_landmark",
                            "cultural_landmark",
                            "monument",
                            "museum",
                            "art_gallery",
                            "tourist_attraction",
                            "tourist_information_center",
                        )

                        LocationType.Restaurant -> listOf(
                            "bagel_shop",
                            "bakery",
                            "bar",
                            "bar_and_grill",
                            "barbecue_restaurant",
                            "breakfast_restaurant",
                            "brunch_restaurant",
                            "buffet_restaurant",
                            "cafe",
                            "cafeteria",
                            "chinese_restaurant",
                            "chocolate_shop",
                            "coffee_shop",
                            "dessert_restaurant",
                            "dessert_shop",
                            "diner",
                            "fast_food_restaurant",
                            "fine_dining_restaurant",
                            "hamburger_restaurant",
                            "ice_cream_shop",
                            "japanese_restaurant",
                            "restaurant",
                        )
                    }
                )
                .setMaxResultCount(15)
                .setRankPreference(SearchNearbyRequest.RankPreference.POPULARITY)
                .build()
            val response: SearchNearbyResponse = placesClient.searchNearby(request).await()
            response.places.map { place ->
                val photoReference =
                    place.photoMetadatas.firstOrNull()?.zza()
                EssentialLocation(
                    name = place.displayName ?: "Local sem nome",
                    description = place.editorialSummary
                        ?: "Não foi possível obter uma descrição.",
                    location = place.location!!,
                    type = type,
                    address = place.formattedAddress,
                    rating = place.rating?.toFloat(),
                    imageUrl = photoReference
                        ?: "https://placehold.co/600x400/EEE/31343C.jpg?text=Imagem+Indispon%C3%ADvel"

                    //"https://maps.googleapis.com/maps/api/place/photo?maxwidth=800&photoreference=$photoReference&key=${apikey}"
                )
            }
        }
}