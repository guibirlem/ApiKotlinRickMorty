package br.com.ulbra.apipersonagens.data

import br.com.ulbra.apipersonagens.model.Personagem
import kotlinx.serialization.Serializable

@Serializable
data class PersonagemResponse(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val gender: String,
    val origin: OrigemResponse,
    val image: String,
    val location: LocalizacaoResponse
)

@Serializable
data class LocalizacaoResponse(val name: String)

@Serializable
data class OrigemResponse(val name: String)

@Serializable
data class PersonagemListResponse(
    val results: List<PersonagemResponse>
)

fun PersonagemResponse.toPersonagem() = Personagem(
    id = id,
    nome = name,
    status = status,
    especie = species,
    genero = gender,
    origem = origin.name,
    imagemUrl = image,
    localizacao = location.name
)
