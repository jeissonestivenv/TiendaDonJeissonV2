package com.example.avatarspark.activities.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.avatarspark.R

class WelcomeAdmin : AppCompatActivity(){

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.welcome_admin)


        val btnPerfilAdmin = findViewById<Button>(R.id.btnAdminPerfiles)
        val btnProductosAdmin = findViewById<Button>(R.id.btnAdminProductos)
        val btnTiendasAdmin = findViewById<Button>(R.id.btnTiendasAdmin)
        val btnCarritoAdmin = findViewById<Button>(R.id.btnReportes)
        val Admin = findViewById<Button>(R.id.btnIAAdmin)

        btnPerfilAdmin.setOnClickListener {

            startActivity(Intent(this, ProfileAdmin::class.java))
        }

        btnProductosAdmin.setOnClickListener {

            startActivity(Intent(this, ProductosAdmin::class.java))
        }

        btnTiendasAdmin.setOnClickListener {

            startActivity(Intent(this, TiendasUser::class.java))
        }

        btnCarritoAdmin.setOnClickListener {

            startActivity(Intent(this, Catidad::class.java))

        }

    }

}
