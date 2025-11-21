package com.example.avatarspark.activities.activities

object UserManager {

    private var nextId = 4

    private val _listaUsuarios = mutableListOf(
        User(1, "Ana Smith", "ana.s@mail.com", "pass123", "3001234567", "Usuario", "Calle 10 #1-1A"),
        User(2, "Luis Perez", "luis.p@mail.com", "pass456", "3109876543", "Usuario", "Av. Principal #2B"),
        User(3, "Sofia Gomez", "sofia.g@mail.com", "pass789", "3205554433", "Administrador", "Carrera 5 #3C")
    )

    val listaUsuarios: List<User>
        get() = _listaUsuarios

    fun crearUsuario(nombre: String, email: String, password: String, telefono: String): User {
        val newUser = User(
            id = nextId++,
            nombre = nombre,
            email = email,
            password = password,
            telefono = telefono
        )
        _listaUsuarios.add(newUser)
        return newUser
    }

    fun eliminarUsuario(userId: Int) {
        _listaUsuarios.removeAll { it.id == userId }
    }

    fun getUsuarioPorId(userId: Int): User? {
        return _listaUsuarios.find { it.id == userId }
    }


    fun actualizarUsuario(updatedUser: User) {
        val index = _listaUsuarios.indexOfFirst { it.id == updatedUser.id }
        if (index != -1) {
            // Reemplaza el objeto User antiguo por el objeto actualizado
            _listaUsuarios[index] = updatedUser
        }
    }
}