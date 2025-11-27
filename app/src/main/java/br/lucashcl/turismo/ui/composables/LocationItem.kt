package br.lucashcl.turismo.ui.composables

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Hotel
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Tour
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import br.lucashcl.turismo.core.data.EssentialLocation
import br.lucashcl.turismo.core.data.LocationType
import br.lucashcl.turismo.ui.icons.Star

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EssentialLocationItem(
    location: EssentialLocation,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        val icon = when (location.type) {
            LocationType.Hotel -> Icons.Default.Hotel
            LocationType.Restaurant -> Icons.Default.Restaurant
            LocationType.Attraction -> Icons.Default.Tour
        }
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(40.dp),
            tint = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.width(12.dp))

        // Conteúdo principal
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = location.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if (!location.address.isNullOrBlank()) {
                Text(
                    text = location.address,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
//            Text(
//                text = "Tipo: ${location.type.replaceFirstChar { it.uppercase() }}",
//                style = MaterialTheme.typography.bodySmall,
//                color = MaterialTheme.colorScheme.onSurfaceVariant
//            )
        }

        // Rating com estrelas
        if (location.rating != null) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "${location.rating}/5",
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Medium
                )
                Spacer(modifier = Modifier.width(4.dp))
                Row {
                    repeat(5) { index ->
                        Icon(
                            imageVector = Star,
                            contentDescription = null,
                            modifier = Modifier.size(12.dp),
                            tint = if (index < location.rating!!.toInt()) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}