package br.com.ulbra.apipersonagens.model

data class Personagem(
    val id: Int,
    val nome: String,
    val status: String,
    val especie: String,
    val genero: String,
    val origem: String,
    val imagemUrl: String,
    val localizacao: String
)
