package com.example.pokeapi.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokeapi.Client.RetrofitClient
import com.example.pokeapi.model.Pokemon
import com.example.pokeapi.service.PokemonListResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class PokemonState {
    data class IDLE(val pokemons: List<Pokemon>) : PokemonState()
    object Cargando : PokemonState()
    data class Exito(val pokemon: Pokemon) : PokemonState()
    data class Error(val mensaje: String) : PokemonState()
}
class PokemonViewModel : ViewModel() {

    private val _state = MutableStateFlow<PokemonState>(PokemonState.Cargando)
    val state: StateFlow<PokemonState> = _state

    fun buscarPokemon(nombre: String) {
        viewModelScope.launch {
            _state.value = PokemonState.Cargando
            try {
                val pokemon = RetrofitClient.service.getPokemon(nombre.lowercase())
                _state.value = PokemonState.Exito(pokemon)
            } catch (e: Exception) {
                _state.value = PokemonState.Error("Pokemon no encontrado")
            }
        }
    }

    suspend fun getPokemons() {
        _state.value = PokemonState.Cargando
        try {
            val response = RetrofitClient.service.getPokemonList()

            val pokemons = response.results.map { basic ->
                RetrofitClient.service.getPokemon(basic.name)
            }

            _state.value = PokemonState.IDLE(pokemons)
        } catch (e: Exception) {
            _state.value = PokemonState.Error("Error al cargar pokémons")
        }
    }
}