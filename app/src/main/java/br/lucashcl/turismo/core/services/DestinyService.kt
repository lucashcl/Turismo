package br.lucashcl.turismo.core.services

import br.lucashcl.turismo.core.data.Destiny
import com.google.android.gms.maps.model.LatLng
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

val destinies = listOf(
    Destiny(
        name = "Paris",
        imageUrl = "https://media.istockphoto.com/id/1665716741/pt/foto/aerial-view-of-paris-france-overlooking-the-famous-eiffel-tower-sunrise-in-the-background.jpg?s=1024x1024&w=is&k=20&c=MAKfri85JIB_UHHYQm8AYQPErUq0uQOM87CPFzRDboo=",
        location = LatLng(48.8566, 2.3522)
    ),
    Destiny(
        name = "Nova Iorque",
        imageUrl = "https://media.istockphoto.com/id/1784887067/pt/foto/aerial-photo-tour-to-the-statue-of-liberty-new-york-this-is-a-top-destination-when-visiting.jpg?s=1024x1024&w=is&k=20&c=-asVVehKzDFbn-5XYhPw0MG8eQwa9BIxSAix9Ru1090=",
        location = LatLng(40.7128, -74.0060)
    ),
    // roma, tóquio, barcelona, londres
)

class DestinyService {
    suspend fun getPopularDestinies(): List<Destiny> = withContext(Dispatchers.IO) {
        return@withContext destinies
    }

    suspend fun searchDestinies(query: String): List<Destiny> = withContext(Dispatchers.IO) {
        return@withContext destinies.filter {
            it.name.contains(query, ignoreCase = true)
        }
    }
}