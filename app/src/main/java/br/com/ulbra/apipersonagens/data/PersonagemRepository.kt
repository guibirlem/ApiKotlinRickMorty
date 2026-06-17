package br.com.ulbra.apipersonagens.data

import android.util.Log
import br.com.ulbra.apipersonagens.model.Personagem
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

class PersonagemRepository {

    private val client = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(15, TimeUnit.SECONDS)
        .build()

    private val api: PersonagemApi = Retrofit.Builder()
        .baseUrl("https://rickandmortyapi.com/api/")
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(PersonagemApi::class.java)

    suspend fun listarPersonagens(): List<Personagem> {
        Log.d("PersonagemRepo", "Iniciando chamada listarPersonagens")
        return try {
            val response = api.listarPersonagens()
            Log.d("PersonagemRepo", "Resposta recebida: ${response.results?.size ?: 0} itens")
            response.results?.map { it.toPersonagem() } ?: emptyList()
        } catch (e: Exception) {
            Log.e("PersonagemRepo", "Erro na chamada da API", e)
            throw e
        }
    }

    suspend fun buscarPersonagem(id: Int): Personagem {
        return api.buscarPersonagem(id).toPersonagem()
    }
}
