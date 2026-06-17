package br.com.ulbra.apipersonagens.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.ulbra.apipersonagens.data.PersonagemRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PersonagemViewModel : ViewModel() {

    private val repository = PersonagemRepository()

    private val _uiState = MutableStateFlow(PersonagemUiState())
    val uiState: StateFlow<PersonagemUiState> = _uiState.asStateFlow()

    fun carregarPersonagens() {
        viewModelScope.launch {
            _uiState.update { it.copy(carregando = true, erro = null) }
            try {
                val personagens = repository.listarPersonagens()
                _uiState.update { it.copy(personagens = personagens, carregando = false) }
            } catch (e: Exception) {
                Log.e("PersonagemViewModel", "Erro ao carregar personagens", e)
                _uiState.update { 
                    it.copy(
                        erro = "Erro: ${e.localizedMessage ?: "Falha na conexão"}", 
                        carregando = false 
                    ) 
                }
            }
        }
    }

    fun carregarDetalhe(id: Int) {
        viewModelScope.launch {
            _uiState.update { it.copy(carregando = true, erro = null) }
            try {
                val personagem = repository.buscarPersonagem(id)
                _uiState.update { it.copy(personagemDetalhe = personagem, carregando = false) }
            } catch (e: Exception) {
                Log.e("PersonagemViewModel", "Erro ao carregar detalhe", e)
                _uiState.update { 
                    it.copy(
                        erro = "Erro ao carregar detalhe: ${e.localizedMessage}", 
                        carregando = false 
                    ) 
                }
            }
        }
    }
}
