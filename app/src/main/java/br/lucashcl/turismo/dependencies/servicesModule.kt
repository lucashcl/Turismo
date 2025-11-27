package br.lucashcl.turismo.dependencies

import androidx.activity.ComponentActivity
import br.lucashcl.turismo.core.services.AuthenticationService
import br.lucashcl.turismo.core.services.DestinyService
import br.lucashcl.turismo.core.services.LocationService
import br.lucashcl.turismo.core.services.PermissionManagerService
import br.lucashcl.turismo.core.services.TimelineService
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.libraries.places.api.net.PlacesClient
import org.koin.dsl.module

val servicesModule = module {
    single<PermissionManagerService> {
        PermissionManagerService(get<ComponentActivity>())
    }
    single<LocationService> {
        LocationService(
            get<PlacesClient>(),
            get<FusedLocationProviderClient>()
        )
    }
    single<AuthenticationService> {
        AuthenticationService()
    }
    single<DestinyService> {
        DestinyService()
    }
    single<TimelineService> {
        TimelineService()
    }
}