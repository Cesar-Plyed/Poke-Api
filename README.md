# PokeAPI Android App

A simple Android application built with **Kotlin** and **Jetpack Compose** that consumes the [PokeAPI](https://pokeapi.co/) to display Pokémon information.

---

## Features

- Shows a list of the first 20 Pokémon automatically on load
- Search any Pokémon by name
- Displays name, height, weight, and types for each Pokémon
- Loading and error states handled

---

## Tech Stack

| Technology | Purpose |
|---|---|
| Kotlin | Main programming language |
| Jetpack Compose | UI framework |
| Retrofit | HTTP client for API calls |
| Gson | JSON to Kotlin object converter |
| ViewModel | Manages UI state |
| Coroutines | Asynchronous programming |
| StateFlow | Reactive state management |

---

## Project Structure

```
com.example.pokeapi/
├── Client/
│   └── RetrofitClient.kt       # Retrofit setup and base URL
├── model/
│   └── Pokemon.kt              # Data classes for API response
├── screen/
│   └── PokemonScreen.kt        # UI composables
├── service/
│   └── PokeApiService.kt       # API endpoints interface
├── viewModel/
│   └── PokemonViewModel.kt     # State and business logic
└── MainActivity.kt             # App entry point
```

---

## Architecture

This project follows the **MVVM (Model-View-ViewModel)** pattern with a simple state machine:

```
UI (Compose) → Events → ViewModel → Retrofit → PokeAPI
     ↑                      |
     └──── StateFlow ────────┘
```

### States

```kotlin
sealed class PokemonState {
    object IDLE     // Initial state, shows the list of 20 Pokémon
    object Cargando // Loading, shows a spinner
    data class Exito   // Success, shows a single Pokémon card
    data class Error   // Error, shows an error message
}
```

---

## Getting Started

### Requirements

- Android Studio Hedgehog or higher
- Android SDK 26+
- Internet connection (physical device or emulator)

### Installation

1. Clone the repository
```bash
git clone https://github.com/yourusername/pokeapi-android.git
```

2. Open the project in Android Studio

3. Connect your Android device with USB debugging enabled or start an emulator

4. Run the app with `Shift + F10`

---

## API Reference

This app uses the public [PokéAPI](https://pokeapi.co/) — no API key required.

| Endpoint | Description |
|---|---|
| `GET /pokemon?limit=20` | Returns first 20 Pokémon names |
| `GET /pokemon/{name}` | Returns full details of a Pokémon |

---

## Dependencies

In `build.gradle.kts`:

```kotlin
implementation("com.squareup.retrofit2:retrofit:2.9.0")
implementation("com.squareup.retrofit2:converter-gson:2.9.0")
implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")
implementation("androidx.compose.material:material-icons-extended:1.6.0")
```

---

## GitHub Topics

Suggested tags for your repository:

`kotlin` `android` `jetpack-compose` `retrofit` `pokeapi` `mvvm` `coroutines` `material3` `stateflow` `rest-api`

---
