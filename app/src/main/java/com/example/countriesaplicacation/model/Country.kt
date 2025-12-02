package com.example.countriesaplicacation.model

data class Country(
    val name: Name,
    val flags: Flags
)

data class Name(
    val common: String
)

data class Flags(
    val png: String
)

