package br.lucashcl.turismo.ui.screens.reviews

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow

data class ReviewsScreen(val location: EssentialLocation) : Screen {
    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        val showReviewSheet = remember { mutableStateOf(false) }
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
                            navigator.pop()
                        }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Voltar"
                            )
                        }
                    }
                )
            }
        ) {
            Column {
                if (showReviewSheet.value) {
                    ModalBottomSheet(onDismissRequest = { showReviewSheet.value = false }) {
                        val stars = remember { mutableStateOf(0) }
                        val review = remember { mutableStateOf("") }
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Sua avaliação",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.SemiBold
                                )

                                Row {
                                    (1..5).forEach { starNumber ->
                                        IconButton(onClick = {
                                            stars.value = starNumber
                                        }) {
                                            Icon(
                                                imageVector = if (stars.value >= starNumber)
                                                    Icons.Default.Star
                                                else
                                                    Icons.Outlined.Star,
                                                contentDescription = "$starNumber ${if (starNumber == 1) "estrela" else "estrelas"}",
                                                tint = if (stars.value >= starNumber)
                                                    Color(0xFFe0e040)
                                                else
                                                    Color.Unspecified
                                            )
                                        }
                                    }
                                }
                            }
                            Column {
                                Text(
                                    text = "Escreva seus comentário",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.SemiBold
                                )
                                OutlinedTextField(
                                    value = review.value,
                                    onValueChange = { review.value = it },
                                    placeholder = { Text("Comentário") },
                                    shape = RoundedCornerShape(8.dp),
                                    singleLine = false,
                                    maxLines = 10,
                                    colors = OutlinedTextFieldDefaults.colors(
                                        unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainer,
                                        focusedContainerColor = MaterialTheme.colorScheme.surfaceContainer,
                                        disabledContainerColor = MaterialTheme.colorScheme.surfaceContainer,
                                        unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                                        focusedBorderColor = MaterialTheme.colorScheme.outline,
                                        disabledBorderColor = MaterialTheme.colorScheme.outline
                                    ),
                                    modifier = Modifier
                                        .height(100.dp)
                                        .fillMaxWidth()
                                )
                            }
                            Row(
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "Adicionar fotos",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.SemiBold
                                )
                                OutlinedButton(
                                    onClick = {},
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text("Selecionar")
                                }
                            }

                            Button(
                                onClick = { showReviewSheet.value = false },
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Enviar avaliação")
                            }
                        }
                    }
                }
                Box(
                    modifier = Modifier
                        .background(Color.LightGray)
                        .fillMaxWidth()
                        .aspectRatio(1f)
                ) {

                }
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "Sobre",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        location.description ?: "Descrição não disponível",
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Justify
                    )

                    Text(
                        text = "Horário",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold
                    )

                    Row(
                        // justify between
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column {
                            Text("Visita")
                            Text(
                                "08:00 - 18:00",
                                color = MaterialTheme.colorScheme.outline
                            )
                        }
                        Button(onClick = {}, shape = RoundedCornerShape(8.dp)) {
                            Text("Editar")
                        }
                    }

                    Text(
                        text = "Avaliações",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold
                    )

                    Text(
                        """
                            Compartilhe sua experiência e ajude outros viajantes a descobrir o melhor do Museu de Arte Moderna.
                        """.trimIndent()
                    )

                    Button(
                        onClick = { showReviewSheet.value = true },
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Escrever uma avaliação")
                    }
                }
            }
        }
    }
}