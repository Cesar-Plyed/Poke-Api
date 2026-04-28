package com.example.pokeapi.model

data class Pokemon(
    val name: String,
    val height: Int,
    val weight: Int,
    val sprites: Sprites,
    val types: List<TypeSlot>
)

data class Sprites(
    val front_default: String
)

data class TypeSlot(
    val type: TypeInfo
)

data class TypeInfo(
    val name: String
)