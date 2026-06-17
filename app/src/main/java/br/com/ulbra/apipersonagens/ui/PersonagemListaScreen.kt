package br.com.ulbra.apipersonagens.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PersonagemListaScreen(
    state: PersonagemUiState,
    onPersonagemClick: (Int) -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        if (state.carregando) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        } else if (state.erro != null) {
            Text(
                text = state.erro,
                modifier = Modifier.align(Alignment.Center),
                color = MaterialTheme.colorScheme.error
            )
        } else {
            LazyColumn {
                items(state.personagens) { personagem ->
                    PersonagemCard(
                        personagem = personagem,
                        onClick = { onPersonagemClick(personagem.id) }
                    )
                }
            }
        }
    }
}
