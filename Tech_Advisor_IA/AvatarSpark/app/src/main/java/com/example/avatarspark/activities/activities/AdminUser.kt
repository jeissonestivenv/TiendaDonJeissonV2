package com.example.avatarspark.activities.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.avatarspark.R
import com.google.android.material.button.MaterialButton

class AdminUser : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.admin)

        val btnUsuario = findViewById<Button>(R.id.buttonAdmin)
        val btnAdmin   = findViewById<Button>(R.id.buttonUsuario)

        btnUsuario.setOnClickListener {

            startActivity(Intent(this, LoginAdmin::class.java))
        }

        btnAdmin.setOnClickListener {

            startActivity(Intent(this, Login_user::class.java))
        }
    }
}
