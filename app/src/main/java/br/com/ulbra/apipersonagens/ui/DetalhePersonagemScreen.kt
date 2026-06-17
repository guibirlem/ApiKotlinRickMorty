package br.com.ulbra.apipersonagens.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalhePersonagemScreen(
    id: Int,
    uiState: PersonagemUiState,
    onCarregarDetalhe: (Int) -> Unit,
    onVoltar: () -> Unit
) {
    LaunchedEffect(id) {
        onCarregarDetalhe(id)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalhe") },
                navigationIcon = {
                    IconButton(onClick = onVoltar) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar")
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            when {
                uiState.carregando -> CircularProgressIndicator()
                uiState.erro != null -> Text(uiState.erro)
                uiState.personagemDetalhe != null -> {
                    val p = uiState.personagemDetalhe
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.padding(24.dp)
                    ) {
                        AsyncImage(
                            model = p.imagemUrl,
                            contentDescription = p.nome,
                            modifier = Modifier
                                .size(120.dp)
                                .clip(CircleShape)
                        )
                        Text(text = p.nome, style = MaterialTheme.typography.headlineMedium)
                        Text(text = "Status: ${p.status}")
                        Text(text = "Espécie: ${p.especie}")
                        Text(text = "Localização: ${p.localizacao}")
                    }
                }
            }
        }
    }
}
