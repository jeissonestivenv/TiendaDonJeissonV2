package com.example.avatarspark.activities.activities

import android.os.Bundle
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.avatarspark.R
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class AdminEditUserActivity : AppCompatActivity() { // ⬅️ Nuevo nombre

    private val EXTRA_USER_ID = "extra_user_id"
    private var currentUserId: Int = -1
    private var originalUser: User? = null

    // Vistas
    private lateinit var etNombre: TextInputEditText
    private lateinit var etEmail: TextInputEditText
    private lateinit var etTelefono: TextInputEditText
    private lateinit var etDireccion: TextInputEditText
    private lateinit var rgRol: RadioGroup
    private lateinit var rbUsuario: RadioButton
    private lateinit var rbAdmin: RadioButton
    private lateinit var btnGuardar: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // ⚠️ Asegúrate de que el XML se llame activity_admin_edit_user.xml (o usa el que te pasé)
        setContentView(R.layout.activity_admin_edit_user)

        // 1. Enlazar Vistas (Usando los IDs del XML que te proporcioné)
        etNombre = findViewById(R.id.etNombre)
        etEmail = findViewById(R.id.etEmail)
        etTelefono = findViewById(R.id.etTelefono)
        etDireccion = findViewById(R.id.etDireccion)
        rgRol = findViewById(R.id.rgRol)
        rbUsuario = findViewById(R.id.rbUsuario)
        rbAdmin = findViewById(R.id.rbAdmin)
        btnGuardar = findViewById(R.id.btnGuardar)

        // 2. Cargar datos del usuario
        currentUserId = intent.getIntExtra(EXTRA_USER_ID, -1)
        if (currentUserId != -1) {
            cargarDatosUsuario(currentUserId)
        } else {
            Toast.makeText(this, "Error de sistema: No se recibió ID de usuario.", Toast.LENGTH_LONG).show()
            finish()
        }

        // 3. Configurar Listener de Guardar
        btnGuardar.setOnClickListener {
            guardarCambios()
        }
    }

    private fun cargarDatosUsuario(userId: Int) {
        originalUser = UserManager.getUsuarioPorId(userId)

        if (originalUser != null) {
            etNombre.setText(originalUser!!.nombre)
            etEmail.setText(originalUser!!.email)
            etTelefono.setText(originalUser!!.telefono)
            etDireccion.setText(originalUser!!.direccion)

            // Selecciona el RadioButton correcto según el rol
            if (originalUser!!.rol == "Administrador") {
                rbAdmin.isChecked = true
            } else {
                rbUsuario.isChecked = true
            }
        } else {
            Toast.makeText(this, "Error: Usuario con ID $userId no encontrado.", Toast.LENGTH_LONG).show()
            finish()
        }
    }

    private fun guardarCambios() {
        val user = originalUser
        if (user == null) { return }

        // Recopilar datos
        val nuevoNombre = etNombre.text.toString().trim()
        val nuevoEmail = etEmail.text.toString().trim()
        val nuevoTelefono = etTelefono.text.toString().trim()
        val nuevaDireccion = etDireccion.text.toString().trim()

        val rolId = rgRol.checkedRadioButtonId
        val nuevoRol = if (rolId == R.id.rbAdmin) "Administrador" else "Usuario"

        // Creación del objeto User actualizado
        val updatedUser = user.copy(
            nombre = nuevoNombre,
            email = nuevoEmail,
            telefono = nuevoTelefono,
            direccion = nuevaDireccion,
            rol = nuevoRol
        )

        // Actualizar el usuario en el manager
        UserManager.actualizarUsuario(updatedUser)

        Toast.makeText(this, "Cambios guardados para ${updatedUser.nombre}.", Toast.LENGTH_SHORT).show()
        finish()
    }
}