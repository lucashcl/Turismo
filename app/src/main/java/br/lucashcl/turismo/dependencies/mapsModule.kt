package br.lucashcl.turismo.dependencies

import android.content.Context
import br.lucashcl.turismo.BuildConfig
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.libraries.places.api.Places
import com.google.android.libraries.places.api.net.PlacesClient
import org.koin.dsl.module

val mapsModule = module {
    single<PlacesClient> {
        val apikey = BuildConfig.MAPS_API_KEY
        Places.initializeWithNewPlacesApiEnabled(get<Context>(), apikey)
        Places.createClient(get<Context>())
    }
    single<FusedLocationProviderClient> {
        LocationServices.getFusedLocationProviderClient(get<Context>())
    }
}