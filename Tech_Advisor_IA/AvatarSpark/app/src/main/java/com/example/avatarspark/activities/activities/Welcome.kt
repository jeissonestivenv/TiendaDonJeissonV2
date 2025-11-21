package com.example.avatarspark.activities.activities

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Location
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import com.example.avatarspark.R
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices

class Welcome : AppCompatActivity() {

    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private val LOCATION_PERMISSION_REQUEST = 100

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.welcome)

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)

        val btnPerfil = findViewById<Button>(R.id.btnPerfil)
        val btnProductos = findViewById<Button>(R.id.btnProductos)
        val btnTiendas = findViewById<Button>(R.id.btnTiendas)
        val btnCarrito = findViewById<Button>(R.id.btnCarrito)
        val btnIA = findViewById<Button>(R.id.btnIA)
        val btnUbicacion = findViewById<Button>(R.id.btnUbicacion)

        btnPerfil.setOnClickListener {
            startActivity(Intent(this, ProfileUser::class.java))
        }

        btnProductos.setOnClickListener {
            startActivity(Intent(this, ProductosUser::class.java))
        }

        btnTiendas.setOnClickListener {
            startActivity(Intent(this, TiendasUser::class.java))
        }

        btnCarrito.setOnClickListener {
            startActivity(Intent(this, CarritoUser::class.java))
        }

        btnUbicacion.setOnClickListener {
            obtenerUbicacion()
        }
    }

    private fun obtenerUbicacion() {
        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
                LOCATION_PERMISSION_REQUEST
            )
            return
        }

        fusedLocationClient.lastLocation.addOnSuccessListener { location: Location? ->
            if (location != null) {
                val lat = location.latitude
                val lon = location.longitude
                Toast.makeText(this, "Ubicación actual:\nLat: $lat\nLon: $lon", Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(this, "No se pudo obtener la ubicación", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == LOCATION_PERMISSION_REQUEST) {
            if ((grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED)) {
                obtenerUbicacion()
            } else {
                Toast.makeText(this, "Permiso de ubicación denegado", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
