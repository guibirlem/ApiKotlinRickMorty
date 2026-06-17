package br.com.ulbra.apipersonagens.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaPersonagensScreen(
    uiState: PersonagemUiState,
    onPersonagemClick: (Int) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Rick and Morty") })
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when {
                uiState.carregando -> CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                uiState.erro != null -> Text(
                    text = uiState.erro,
                    modifier = Modifier.align(Alignment.Center)
                )
                else -> LazyColumn {
                    items(uiState.personagens, key = { it.id }) { personagem ->
                        PersonagemCard(
                            personagem = personagem,
                            onClick = { onPersonagemClick(personagem.id) }
                        )
                    }
                }
            }
        }
    }
}
