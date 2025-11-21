package com.example.avatarspark.activities.activities

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.avatarspark.R
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputLayout

class LoginAdmin : AppCompatActivity() {

    private val ADMIN_EMAIL = "admin@ucompensar.edu.co"
    private val ADMIN_PASS  = "admin2025"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.login_admin)

        val tilEmail = findViewById<TextInputLayout>(R.id.tilEmail)
        val tilPass  = findViewById<TextInputLayout>(R.id.tilPassword)
        val etEmail  = findViewById<EditText>(R.id.editTextEmail)
        val etPass   = findViewById<EditText>(R.id.editTextPassword)
        val btnLogin = findViewById<MaterialButton>(R.id.buttonIniciarAdmin)

        btnLogin.setOnClickListener {
            val email = etEmail.text?.toString()?.trim().orEmpty()
            val pass  = etPass.text?.toString().orEmpty()

            tilEmail.error = null
            tilPass.error = null

            if (email.isEmpty()) { tilEmail.error = "Ingresa el email"; return@setOnClickListener }
            if (pass.isEmpty())  { tilPass.error  = "Ingresa la contraseña"; return@setOnClickListener }

            if (email == ADMIN_EMAIL && pass == ADMIN_PASS) {
                Toast.makeText(this, "Acceso de administrador concedido", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, WelcomeAdmin::class.java))
                finish()
            } else {
                if (email != ADMIN_EMAIL) tilEmail.error = "Email de administrador inválido"
                if (pass  != ADMIN_PASS)  tilPass.error  = "Contraseña incorrecta"
                Toast.makeText(this, "Credenciales inválidas", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
