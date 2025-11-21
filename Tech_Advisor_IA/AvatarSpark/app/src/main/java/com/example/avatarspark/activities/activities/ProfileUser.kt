package com.example.avatarspark.activities.activities

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.avatarspark.R
import com.google.android.material.button.MaterialButton

class ProfileUser : AppCompatActivity() {

    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var btnEditarPerfil: MaterialButton
    private lateinit var txtVolver: TextView

    // Identificadores de los TextView
    private lateinit var txtNombreValor: TextView
    private lateinit var txtEmailValor: TextView
    private lateinit var txtTelefonoValor: TextView
    private lateinit var txtRolValor: TextView
    private lateinit var txtDireccionValor: TextView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.profile)

        // 1. Inicializar SharedPreferences
        // Debe ser el mismo nombre que usaste en RegisterUser y Login_user
        sharedPreferences = getSharedPreferences("MisDatos", MODE_PRIVATE)

        // 2. Referencias del Layout
        txtNombreValor = findViewById(R.id.txtNombreValor)
        txtEmailValor = findViewById(R.id.txtEmailValor)
        txtTelefonoValor = findViewById(R.id.txtTelefonoValor)
        txtRolValor = findViewById(R.id.txtRolValor)
        txtDireccionValor = findViewById(R.id.txtDireccionValor)
        btnEditarPerfil = findViewById(R.id.btnEditarPerfil)
        txtVolver = findViewById(R.id.txtVolver)

        // 3. Cargar y mostrar datos
        cargarDatosPerfil()

        // 4. Configurar eventos
        btnEditarPerfil.setOnClickListener {
            // Ir a la actividad de edición
            val intent = Intent(this, EditProfileActivity::class.java)
            startActivity(intent)
        }

        txtVolver.setOnClickListener {
            onBackPressed() // Vuelve a la actividad anterior
        }
    }

    override fun onResume() {
        super.onResume()
        // Recargar los datos si el usuario regresa de la pantalla de edición
        cargarDatosPerfil()
    }

    private fun cargarDatosPerfil() {
        // Obtenemos los valores. Usamos valores por defecto si no existen ("N/A")
        val nombre = sharedPreferences.getString("nombre", "N/A")
        val email = sharedPreferences.getString("email", "N/A")
        val telefono = sharedPreferences.getString("telefono", "N/A")
        // El 'rol' y la 'dirección' no se guardan en RegisterUser, así que los definiremos por defecto o pediremos que se editen.
        val rol = sharedPreferences.getString("rol", "Usuario") // Asumimos un rol por defecto
        val direccion = sharedPreferences.getString("direccion", "Sin dirección registrada")

        // Asignar los valores a los TextViews
        txtNombreValor.text = nombre
        txtEmailValor.text = email
        txtTelefonoValor.text = telefono
        txtRolValor.text = rol
        txtDireccionValor.text = direccion
    }
}