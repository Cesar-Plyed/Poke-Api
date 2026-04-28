package com.example.pokeapi.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pokeapi.model.Pokemon
import com.example.pokeapi.viewModel.PokemonState
import com.example.pokeapi.viewModel.PokemonViewModel

@Composable
fun PokemonScreen(
    viewModel: PokemonViewModel = viewModel()
) {
    val state by viewModel.state.collectAsState()
    var busqueda by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        viewModel.getPokemons()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Buscador
        TextField(
            value = busqueda,
            onValueChange = { busqueda = it },
            label = { Text("Buscar Pokémon") },
            modifier = Modifier.fillMaxWidth(),
            trailingIcon = {
                IconButton(onClick = { viewModel.buscarPokemon(busqueda) }) {
                    Icon(Icons.Default.Search, contentDescription = "Buscar")
                }
            }
        )

        // Estado
        when (val s = state) {
            is PokemonState.IDLE -> {
                ListOfPokemons(pokemons = s.pokemons)
            }
            is PokemonState.Cargando -> {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
            }

            is PokemonState.Exito -> {
                TarjetaPokemon(pokemon = s.pokemon)
            }

            is PokemonState.Error -> {
                Text(
                    text = s.mensaje,
                    color = MaterialTheme.colorScheme.error
                )
            }
            else -> {
                Text(
                    text = "Hubo un error",
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}

@Composable
fun ListOfPokemons(pokemons: List<Pokemon>){
    pokemons.forEach { p -> TarjetaPokemon(p) }
}

@Composable
fun TarjetaPokemon(pokemon: Pokemon) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = pokemon.name.replaceFirstChar { it.uppercase() },
                style = MaterialTheme.typography.headlineMedium
            )
            Text("Altura: ${pokemon.height / 10.0} m")
            Text("Peso: ${pokemon.weight / 10.0} kg")
            Text("Tipos: ${pokemon.types.joinToString { it.type.name }}")
        }
    }
}