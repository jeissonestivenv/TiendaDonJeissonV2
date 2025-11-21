package com.example.avatarspark.activities.activities

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Log
import android.widget.EditText
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.avatarspark.R
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.google.android.material.button.MaterialButton

class Login_user : AppCompatActivity() {

    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var googleSignInClient: GoogleSignInClient

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.login)

        sharedPreferences = getSharedPreferences("MisDatos", MODE_PRIVATE)

        val etEmail = findViewById<EditText>(R.id.editTextEmail)
        val etPassword = findViewById<EditText>(R.id.editTextPassword)
        val btnLogin = findViewById<MaterialButton>(R.id.buttonloginadmin)
        val btnCrearCuenta = findViewById<MaterialButton>(R.id.buttonCrearCuenta)
        val btnGoogle = findViewById<com.google.android.gms.common.SignInButton>(R.id.btnGoogle)

        // ⚙️ Configuración de Google Sign-In
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestEmail()
            .build()
        googleSignInClient = GoogleSignIn.getClient(this, gso)

        // Verificar si ya hay sesión activa
        val cuenta = GoogleSignIn.getLastSignedInAccount(this)
        if (cuenta != null) {
            irAHome(cuenta)
        }

        // 🔹 Inicio con Google
        btnGoogle.setOnClickListener {
            val signInIntent = googleSignInClient.signInIntent
            googleLauncher.launch(signInIntent)
        }

        // 🔹 Inicio con correo y contraseña
        btnLogin.setOnClickListener {
            val emailIngresado = etEmail.text?.toString()?.trim()
            val passwordIngresada = etPassword.text?.toString()?.trim()

            val emailGuardado = sharedPreferences.getString("email", null)
            val passwordGuardada = sharedPreferences.getString("password", null)

            if (emailIngresado.isNullOrEmpty() || passwordIngresada.isNullOrEmpty()) {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (emailIngresado.equals(emailGuardado, ignoreCase = true) &&
                passwordIngresada == passwordGuardada
            ) {
                sharedPreferences.edit().putBoolean("isLoggedIn", true).apply()
                Toast.makeText(this, "Inicio de sesión exitoso", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, Welcome::class.java))
                finish()
            } else {
                Toast.makeText(this, "Correo o contraseña incorrectos", Toast.LENGTH_SHORT).show()
            }
        }

        // 🔹 Crear cuenta
        btnCrearCuenta.setOnClickListener {
            startActivity(Intent(this, RegisterUser::class.java))
            finish()
        }
    }

    // ✅ Resultado de Google Sign-In
    private val googleLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
        try {
            val account = task.getResult(ApiException::class.java)
            if (account != null) {
                irAHome(account)
            }
        } catch (e: ApiException) {
            Log.e("GoogleSignIn", "Error: ${e.statusCode}")
            Toast.makeText(this, "Error al iniciar con Google", Toast.LENGTH_SHORT).show()
        }
    }

    private fun irAHome(account: GoogleSignInAccount) {
        val nombre = account.displayName ?: "Usuario"
        val correo = account.email ?: ""
        sharedPreferences.edit().putString("email", correo).apply()
        Toast.makeText(this, "Bienvenido $nombre", Toast.LENGTH_SHORT).show()
        startActivity(Intent(this, Welcome::class.java))
        finish()
    }
}
