package com.example.pokeapi.service

import com.example.pokeapi.model.Pokemon
import retrofit2.http.GET
import retrofit2.http.Path

interface PokeApiService {

    @GET("pokemon/{name}")
    suspend fun getPokemon(@Path("name") name: String): Pokemon

    @GET("pokemon?limit=20")
    suspend fun getPokemonList(): PokemonListResponse
}

data class PokemonListResponse(
    val results: List<PokemonBasic>
)

data class PokemonBasic(
    val name: String,
    val url: String
)