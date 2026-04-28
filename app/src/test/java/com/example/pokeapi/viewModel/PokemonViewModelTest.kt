package com.example.pokeapi.viewModel

import app.cash.turbine.test
import com.example.pokeapi.model.Pokemon
import com.example.pokeapi.service.PokeApiService
import com.example.pokeapi.service.PokemonBasic
import com.example.pokeapi.service.PokemonListResponse
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class PokemonViewModelTest {

    private lateinit var viewModel: PokemonViewModel
    private val apiService: PokeApiService = mockk()
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        viewModel = PokemonViewModel(apiService)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `buscarPokemon sets Exito state when API call is successful`() = runTest {
        // Given
        val pokemonName = "pikachu"
        val mockPokemon = mockk<Pokemon>()
        coEvery { apiService.getPokemon(pokemonName) } returns mockPokemon

        // When
        viewModel.buscarPokemon(pokemonName)

        // Then
        viewModel.state.test {
            // Initial state (from constructor or previous emit)
            assertEquals(PokemonState.Cargando, awaitItem())
            // Final state
            assertEquals(PokemonState.Exito(mockPokemon), awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `buscarPokemon sets Error state when API call fails`() = runTest {
        // Given
        val pokemonName = "unknown"
        coEvery { apiService.getPokemon(any()) } throws Exception("Not found")

        // When
        viewModel.buscarPokemon(pokemonName)

        // Then
        viewModel.state.test {
            assertEquals(PokemonState.Cargando, awaitItem())
            assertEquals(PokemonState.Error("Pokemon no encontrado"), awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `getPokemons sets IDLE state with list of pokemons`() = runTest {
        // Given
        val mockResponse = PokemonListResponse(
            results = listOf(
                PokemonBasic("bulbasaur", "url1"),
                PokemonBasic("ivysaur", "url2")
            )
        )
        val bulbasaur = mockk<Pokemon>()
        val ivysaur = mockk<Pokemon>()

        coEvery { apiService.getPokemonList() } returns mockResponse
        coEvery { apiService.getPokemon("bulbasaur") } returns bulbasaur
        coEvery { apiService.getPokemon("ivysaur") } returns ivysaur

        // When
        viewModel.getPokemons()

        // Then
        viewModel.state.test {
            assertEquals(PokemonState.Cargando, awaitItem())
            assertEquals(PokemonState.IDLE(listOf(bulbasaur, ivysaur)), awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `getPokemons sets Error state when list fetch fails`() = runTest {
        // Given
        coEvery { apiService.getPokemonList() } throws Exception("Network Error")

        // When
        viewModel.getPokemons()

        // Then
        viewModel.state.test {
            assertEquals(PokemonState.Cargando, awaitItem())
            assertEquals(PokemonState.Error("Error al cargar pokémons"), awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }
}
