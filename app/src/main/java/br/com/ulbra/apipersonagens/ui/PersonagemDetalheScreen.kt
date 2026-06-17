package br.com.ulbra.apipersonagens.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import br.com.ulbra.apipersonagens.model.Personagem
import coil.compose.AsyncImage

@Composable
fun PersonagemDetalheScreen(state: PersonagemUiState) {
    Box(modifier = Modifier.fillMaxSize()) {
        if (state.carregando) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        } else if (state.erro != null) {
            Text(text = state.erro, modifier = Modifier.align(Alignment.Center))
        } else {
            state.personagemDetalhe?.let { p ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    AsyncImage(
                        model = p.imagemUrl,
                        contentDescription = p.nome,
                        modifier = Modifier.size(200.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(text = p.nome, style = MaterialTheme.typography.headlineMedium)
                    Text(text = "Status: ${p.status}")
                    Text(text = "Espécie: ${p.especie}")
                    Text(text = "Gênero: ${p.genero}")
                    Text(text = "Origem: ${p.origem}")
                    Text(text = "Localização: ${p.localizacao}")
                }
            }
        }
    }
}
