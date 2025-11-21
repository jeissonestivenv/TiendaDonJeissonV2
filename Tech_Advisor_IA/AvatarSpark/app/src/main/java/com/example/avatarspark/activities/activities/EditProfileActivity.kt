package com.example.avatarspark.activities.activities

import android.content.SharedPreferences
import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.avatarspark.R
import com.google.android.material.button.MaterialButton

class EditProfileActivity : AppCompatActivity() {

    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var editNombre: EditText
    private lateinit var editEmail: EditText
    private lateinit var editTelefono: EditText
    private lateinit var editDireccion: EditText
    private lateinit var btnGuardar: MaterialButton // ⬅️ CAMBIADO de btnGuardarCambios a btnGuardar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_profile)

        sharedPreferences = getSharedPreferences("MisDatos", MODE_PRIVATE)

        // Referencias de los EditText
        editNombre = findViewById(R.id.editNombre)
        editEmail = findViewById(R.id.editEmail)
        editTelefono = findViewById(R.id.editTelefono)
        editDireccion = findViewById(R.id.editDireccion)
        btnGuardar = findViewById(R.id.btnGuardar) // ⬅️ CAMBIADO el ID de búsqueda

        // 1. Cargar datos actuales en los campos de edición
        cargarDatosParaEditar()

        // 2. Evento para guardar
        btnGuardar.setOnClickListener {
            guardarDatosEditados()
        }
    }

    private fun cargarDatosParaEditar() {
        val nombre = sharedPreferences.getString("nombre", "")
        val email = sharedPreferences.getString("email", "")
        val telefono = sharedPreferences.getString("telefono", "")
        val direccion = sharedPreferences.getString("direccion", "")

        editNombre.setText(nombre)
        editEmail.setText(email)
        editTelefono.setText(telefono)
        editDireccion.setText(direccion)
    }

    private fun guardarDatosEditados() {
        val nuevoNombre = editNombre.text.toString().trim()
        val nuevoEmail = editEmail.text.toString().trim()
        val nuevoTelefono = editTelefono.text.toString().trim()
        val nuevaDireccion = editDireccion.text.toString().trim()

        // Validación simple
        if (nuevoNombre.isEmpty() || nuevoEmail.isEmpty() || nuevoTelefono.isEmpty()) {
            Toast.makeText(this, "Nombre, Email y Teléfono son obligatorios", Toast.LENGTH_LONG).show()
            return
        }

        // Guardar en SharedPreferences
        sharedPreferences.edit().apply {
            putString("nombre", nuevoNombre)
            putString("email", nuevoEmail)
            putString("telefono", nuevoTelefono)
            putString("direccion", nuevaDireccion)
            apply()
        }

        Toast.makeText(this, "Perfil actualizado con éxito", Toast.LENGTH_SHORT).show()
        finish()
    }
}