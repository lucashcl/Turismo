package br.lucashcl.turismo.ui.screens.location

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import br.lucashcl.turismo.core.data.EssentialLocation
import br.lucashcl.turismo.ui.screens.reviews.ReviewsScreen
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import org.koin.compose.koinInject

data class LocationScreen(val location: EssentialLocation) : Screen {
    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    override fun Content() {
        val vm = koinInject<LocationScreenViewmodel>()
        val navigator = LocalNavigator.currentOrThrow
        val addedToTimeline = remember { mutableStateOf(false) }
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = {
                        Text(
                            location.name,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = MaterialTheme.typography.titleMedium.fontSize
                        )
                    },
                    navigationIcon = {
                        IconButton({
                            val pop = navigator.pop()
                            Log.d("MapScreen", "Voltar pressionado, pop: $pop")
                        }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Voltar",
                                modifier = Modifier

                            )
                        }
                    }
                )
            }
        ) {
            Column {
                Box(
                    modifier = Modifier
                        .background(Color.LightGray)
                        .fillMaxWidth()
                        .aspectRatio(1f)
                ) {

                }
                LazyColumn(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    item {
                        Text(
                            text = "Sobre",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    item {
                        Text(
                            location.description ?: "Descrição não disponível",
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.Justify
                        )
                    }
                    item {
                        Text(
                            text = "Informações",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    item { HorizontalDivider() }
                    item {
                        Row {
                            Text(
                                "Preço",
                                color = MaterialTheme.colorScheme.outline,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(Modifier.width(16.dp))
                            Text("R$ 100,00", modifier = Modifier.weight(3f))
                        }
                    }
                    item { HorizontalDivider() }
                    item {
                        Row {
                            Text(
                                "Nota",
                                color = MaterialTheme.colorScheme.outline,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(Modifier.width(16.dp))
                            Text("4.5", modifier = Modifier.weight(3f))
                        }
                    }
                    item {
                        HorizontalDivider()
                    }
                    item {
                        Row {
                            Text(
                                "Horário",
                                color = MaterialTheme.colorScheme.outline,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(Modifier.width(16.dp))
                            Text("8h - 22h", modifier = Modifier.weight(3f))
                        }
                    }
                    item {
                        HorizontalDivider()
                    }
                    item {
                        Row {
                            Text(
                                "Dias abertos",
                                color = MaterialTheme.colorScheme.outline,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(Modifier.width(16.dp))
                            Text("Segunda a Domingo", modifier = Modifier.weight(3f))
                        }
                    }
                    item {
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(onClick = {
                                    navigator.push(ReviewsScreen(location))
                                })
                        ) {
                            Text("Ver avaliações")
                            IconButton(onClick = {}) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = "Ver avaliações",
                                    modifier = Modifier
                                )
                            }
                        }
                    }

                    item {
                        Button(
                            onClick = {
                                vm.addToTimeline(location)
                                addedToTimeline.value = true
                            },
                            shape = RoundedCornerShape(8.dp),
                            enabled = !addedToTimeline.value,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                if (addedToTimeline.value) "Adicionado à Linha do Tempo" else "Adicionar à Linha do Tempo"
                            )
                        }
                    }
                }
            }
        }
    }
}