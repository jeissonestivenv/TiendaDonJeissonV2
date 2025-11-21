package com.example.avatarspark.activities.activities

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.avatarspark.R
import com.google.android.material.button.MaterialButton

class ProductosUser : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var productAdapter: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.products)   // asegúrate que este layout existe

        val txtVolverCatalogo = findViewById<TextView>(R.id.txtVolverCatalogo)
        val btnVerCarrito = findViewById<MaterialButton>(R.id.btnVerCarrito)

        recyclerView = findViewById(R.id.recyclerViewProducts)
        recyclerView.layoutManager = LinearLayoutManager(this)

        cargarProductos()

        txtVolverCatalogo.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        btnVerCarrito.setOnClickListener {
            val intent = Intent(this, CarritoUser::class.java)
            startActivity(intent)
        }
    }

    private fun cargarProductos() {
        // OBTENEMOS PRODUCTOS DEL REPOSITORIO REAL
        val lista = ProductRepository.productos

        productAdapter = ProductAdapter(lista) { producto ->
            agregarAlCarrito(producto)
        }

        recyclerView.adapter = productAdapter
    }

    private fun agregarAlCarrito(producto: Producto) {
        CarritoManager.agregarProducto(producto)
        Toast.makeText(this, "${producto.nombre} añadido al carrito!", Toast.LENGTH_SHORT).show()
    }
}
