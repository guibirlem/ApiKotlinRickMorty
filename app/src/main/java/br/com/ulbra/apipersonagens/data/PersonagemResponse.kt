package br.com.ulbra.apipersonagens.data

import br.com.ulbra.apipersonagens.model.Personagem
import com.google.gson.annotations.SerializedName

data class PersonagemListResponse(
    @SerializedName("results") val results: List<PersonagemResponse>?
)

data class PersonagemResponse(
    @SerializedName("id") val id: Int?,
    @SerializedName("name") val name: String?,
    @SerializedName("status") val status: String?,
    @SerializedName("species") val species: String?,
    @SerializedName("gender") val gender: String?,
    @SerializedName("image") val image: String?,
    @SerializedName("origin") val origin: OriginResponse?,
    @SerializedName("location") val location: LocationResponse?
)

data class OriginResponse(@SerializedName("name") val name: String?)
data class LocationResponse(@SerializedName("name") val name: String?)

fun PersonagemResponse.toPersonagem() = Personagem(
    id = id ?: 0,
    nome = name ?: "Desconhecido",
    status = status ?: "N/A",
    especie = species ?: "N/A",
    genero = gender ?: "N/A",
    origem = origin?.name ?: "Desconhecida",
    imagemUrl = image ?: "",
    localizacao = location?.name ?: "Desconhecida"
)
