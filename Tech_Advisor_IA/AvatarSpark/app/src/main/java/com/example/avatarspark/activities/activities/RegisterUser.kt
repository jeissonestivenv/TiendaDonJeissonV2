package com.example.avatarspark.activities.activities

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.avatarspark.R
import com.google.android.material.button.MaterialButton
import com.google.android.material.checkbox.MaterialCheckBox



class RegisterUser : AppCompatActivity() {

    private lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.register) // tu layout XML

        sharedPreferences = getSharedPreferences("MisDatos", MODE_PRIVATE)

        // Referencias a los campos del XML
        val etNombre         = findViewById<EditText>(R.id.editTextNombre)
        val etEmail          = findViewById<EditText>(R.id.editTextEmail)
        val etPassword       = findViewById<EditText>(R.id.editTextPassword)
        val etConfirmPassword= findViewById<EditText>(R.id.editTextConfirmPassword)
        val etTelefono       = findViewById<EditText>(R.id.editTextTelefono)
        val checkTerminos    = findViewById<CheckBox>(R.id.Terminos)
        val btnCrearCuenta   = findViewById<MaterialButton>(R.id.buttonCrearCuenta)

        // Evento de clic para registrar usuario
        btnCrearCuenta.setOnClickListener {
            val nombre = etNombre.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString()
            val confirmPassword = etConfirmPassword.text.toString()
            val telefono = etTelefono.text.toString().trim()
            val aceptaTerminos = checkTerminos.isChecked

            if (!validarCampos(nombre, email, password, confirmPassword, telefono, aceptaTerminos)) return@setOnClickListener

            guardarDatos(nombre, email, password, telefono)
            Toast.makeText(this, "Registro exitoso", Toast.LENGTH_SHORT).show()

            // Ir al login tras registrar
            startActivity(Intent(this, Login_user::class.java))
            finish()
        }
    }

    private fun validarCampos(
        nombre: String,
        email: String,
        password: String,
        confirmPassword: String,
        telefono: String,
        aceptaTerminos: Boolean
    ): Boolean {
        if (nombre.isEmpty()) {
            Toast.makeText(this, "Ingrese su nombre completo", Toast.LENGTH_SHORT).show()
            return false
        }
        if (email.isEmpty()) {
            Toast.makeText(this, "Ingrese su correo electrónico", Toast.LENGTH_SHORT).show()
            return false
        }
        if (password.isEmpty()) {
            Toast.makeText(this, "Ingrese una contraseña", Toast.LENGTH_SHORT).show()
            return false
        }
        if (confirmPassword.isEmpty()) {
            Toast.makeText(this, "Confirme su contraseña", Toast.LENGTH_SHORT).show()
            return false
        }
        if (password != confirmPassword) {
            Toast.makeText(this, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show()
            return false
        }
        if (telefono.isEmpty()) {
            Toast.makeText(this, "Ingrese su número de teléfono", Toast.LENGTH_SHORT).show()
            return false
        }
        if (!aceptaTerminos) {
            Toast.makeText(this, "Debe aceptar los términos y condiciones", Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }

    private fun guardarDatos(nombre: String, email: String, password: String, telefono: String) {
        sharedPreferences.edit()
            .putString("nombre", nombre)
            .putString("email", email)
            .putString("password", password)
            .putString("telefono", telefono)
            .apply()
    }
}
