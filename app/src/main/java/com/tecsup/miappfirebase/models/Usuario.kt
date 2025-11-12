package com.tecsup.miappfirebase.models

data class Usuario(
    val id: String = "",
    val nombre: String = "",
    val edad: Int = 0
)

data class Perfil(
    val nombreCompleto: String = "",
    val email: String = "",
    val rol: String = "",
    val fechaRegistro: com.google.firebase.Timestamp? = null
)
