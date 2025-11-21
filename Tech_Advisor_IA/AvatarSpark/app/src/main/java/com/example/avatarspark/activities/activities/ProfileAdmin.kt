package com.example.avatarspark.activities.activities

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.avatarspark.R
import com.google.android.material.button.MaterialButton
import androidx.appcompat.app.AlertDialog

class ProfileAdmin : AppCompatActivity() {

    // Vistas
    private lateinit var listUsuarios: ListView
    private lateinit var adapter: ArrayAdapter<String>

    // Botones
    private lateinit var btnCrear: MaterialButton
    private lateinit var btnLeer: MaterialButton
    private lateinit var btnActualizar: MaterialButton
    private lateinit var btnEliminar: MaterialButton

    // Estado
    private var usuarioSeleccionado: User? = null

    // Clave para pasar el ID del usuario a la actividad de edición
    private val EXTRA_USER_ID = "extra_user_id"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Asegúrate de que el XML se llame admin_profile.xml en tu carpeta res/layout
        setContentView(R.layout.admin_profile)

        // 1. Enlazar Views
        listUsuarios = findViewById(R.id.listUsuarios)
        val txtVolver = findViewById<TextView>(R.id.txtVolver)
        btnCrear = findViewById(R.id.btnCrear)
        btnLeer = findViewById(R.id.btnLeer)
        btnActualizar = findViewById(R.id.btnActualizar)
        btnEliminar = findViewById(R.id.btnEliminar)

        // 2. Configurar ListView y Botones Iniciales
        configurarListaUsuarios()
        // Inicialmente los botones CRUD están deshabilitados hasta que se seleccione un usuario
        setCrudButtonsEnabled(false)

        // 3. Configurar Listeners

        // Botón Volver
        txtVolver.setOnClickListener {
            onBackPressed()
        }

        // Selección de ítem en la lista
        listUsuarios.setOnItemClickListener { parent, view, position, id ->
            // Obtiene el objeto User real del UserManager
            usuarioSeleccionado = UserManager.listaUsuarios[position]
            Toast.makeText(this, "Seleccionado: ${usuarioSeleccionado?.nombre}", Toast.LENGTH_SHORT).show()
            setCrudButtonsEnabled(true)
        }

        // Botón CREAR
        btnCrear.setOnClickListener {
            // Navega a la actividad de registro de usuario (RegisterUser.kt)
            val intent = Intent(this, RegisterUser::class.java)
            startActivity(intent)
        }

        // Botón LEER (Ver Detalles)
        btnLeer.setOnClickListener {
            mostrarDetallesUsuario()
        }

        // Botón ACTUALIZAR (Editar)
        btnActualizar.setOnClickListener {
            editarUsuario()
        }

        // Botón ELIMINAR
        btnEliminar.setOnClickListener {
            eliminarUsuarioSeleccionado()
        }
    }

    override fun onResume() {
        super.onResume()
        // Refresca la lista cada vez que se vuelve a esta actividad (después de crear o editar)
        refrescarListaUsuarios()
    }

    private fun configurarListaUsuarios() {
        // Mapea los objetos User a strings para mostrar en el ListView
        val nombresUsuarios = UserManager.listaUsuarios.map { "${it.id}. ${it.nombre} (${it.email})" }

        adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_activated_1, // Layout con estado de selección
            nombresUsuarios
        )
        listUsuarios.adapter = adapter
    }

    private fun refrescarListaUsuarios() {
        // Actualiza el adaptador con la lista actual del UserManager
        val nombresUsuarios = UserManager.listaUsuarios.map { "${it.id}. ${it.nombre} (${it.email})" }
        adapter.clear()
        adapter.addAll(nombresUsuarios)
        adapter.notifyDataSetChanged()

        // Deseleccionar y deshabilitar botones
        usuarioSeleccionado = null
        setCrudButtonsEnabled(false)
    }

    private fun setCrudButtonsEnabled(enabled: Boolean) {
        // Los botones de Leer, Actualizar y Eliminar solo se habilitan con un usuario seleccionado
        btnLeer.isEnabled = enabled
        btnActualizar.isEnabled = enabled
        btnEliminar.isEnabled = enabled
        // El botón Crear siempre está habilitado
        btnCrear.isEnabled = true
    }

    // ... (dentro de la clase ProfileAdmin)

    private fun mostrarDetallesUsuario() {
        val user = usuarioSeleccionado
        if (user != null) {

            // 1. Construir el mensaje con todos los detalles del usuario
            val mensajeDetalles = """
            ID: ${user.id}
            Nombre: ${user.nombre}
            Email: ${user.email}
            Teléfono: ${user.telefono}
            Rol: ${user.rol}
            Dirección: ${user.direccion}
        """.trimIndent() // trimIndent elimina el espacio inicial para un mejor formato

            // 2. Crear y mostrar la ventana emergente (AlertDialog)
            AlertDialog.Builder(this)
                .setTitle("Detalles del Usuario: ${user.nombre}")
                .setMessage(mensajeDetalles)
                .setPositiveButton("Aceptar") { dialog, _ ->
                    dialog.dismiss() // Cierra la ventana
                }
                .show()

        } else {
            Toast.makeText(this, "Seleccione un usuario para ver detalles.", Toast.LENGTH_SHORT).show()
        }
    }

    // Fragmento de ProfileAdmin.kt (dentro de la función editarUsuario())

    private fun editarUsuario() {
        if (usuarioSeleccionado != null) {
            // ⚠️ CAMBIO AQUÍ: Apuntamos a la nueva actividad AdminEditUserActivity
            val intent = Intent(this, AdminEditUserActivity::class.java)
            intent.putExtra(EXTRA_USER_ID, usuarioSeleccionado!!.id)
            startActivity(intent)
        } else {
            Toast.makeText(this, "Seleccione un usuario para editar.", Toast.LENGTH_SHORT).show()
        }
    }

    private fun eliminarUsuarioSeleccionado() {
        val user = usuarioSeleccionado

        if (user != null) {

            // 1. Mostrar Diálogo de Confirmación
            AlertDialog.Builder(this)
                .setTitle("Confirmar Eliminación")
                .setMessage("¿Estás seguro de que deseas eliminar permanentemente al usuario ${user.nombre} (ID: ${user.id})?")
                // Botón POSITIVO: Sí, eliminar
                .setPositiveButton("Eliminar") { dialog, _ ->
                    // Lógica de eliminación real:
                    UserManager.eliminarUsuario(user.id)
                    Toast.makeText(this, "Usuario ${user.nombre} eliminado con éxito.", Toast.LENGTH_SHORT).show()

                    // Refresca la lista y deselecciona
                    refrescarListaUsuarios()
                    dialog.dismiss()
                }
                // Botón NEGATIVO: No, cancelar
                .setNegativeButton("Cancelar") { dialog, _ ->
                    dialog.dismiss()
                }
                .show()

        } else {
            Toast.makeText(this, "Por favor, seleccione un usuario para eliminar.", Toast.LENGTH_SHORT).show()
        }
    }
}