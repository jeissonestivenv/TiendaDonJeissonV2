// User.kt (CORREGIDO)
package com.example.avatarspark.activities.activities

data class User(

    val id: Int,
    var nombre: String,
    var email: String,
    val password: String,
    var telefono: String,
    var rol: String = "Usuario",
    var direccion: String = "No especificada"
)