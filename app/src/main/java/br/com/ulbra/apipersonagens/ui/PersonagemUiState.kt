package br.com.ulbra.apipersonagens.ui

import br.com.ulbra.apipersonagens.model.Personagem
import kotlinx.serialization.Serializable

data class PersonagemUiState(
    val personagens: List<Personagem> = emptyList(),
    val personagemDetalhe: Personagem? = null,
    val carregando: Boolean = false,
    val erro: String? = null
)

@Serializable
object ListaPersonagens

@Serializable
data class DetalhePersonagem(val id: Int)
