package br.com.ulbra.apipersonagens.data

import retrofit2.http.GET
import retrofit2.http.Path

interface PersonagemApi {
    @GET("character")
    suspend fun listarPersonagens(): PersonagemListResponse

    @GET("character/{id}")
    suspend fun buscarPersonagem(@Path("id") id: Int): PersonagemResponse
}