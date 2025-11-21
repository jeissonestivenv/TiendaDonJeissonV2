package com.example.avatarspark.activities.activities

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.avatarspark.R

class ProductosAdmin : AppCompatActivity() {

    private lateinit var imgProducto: ImageView
    private lateinit var editTitulo: EditText
    private lateinit var editDescripcion: EditText
    private lateinit var editPrecio: EditText
    private lateinit var editStock: EditText
    private lateinit var btnCrear: Button
    private lateinit var btnActualizar: Button
    private lateinit var btnEliminar: Button
    private lateinit var btnCambiarImagen: Button
    private lateinit var listProductos: ListView

    private var imagenSeleccionada: Uri? = null
    private var productoSeleccionado: Producto? = null

    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.products_admin)

        inicializarViews()
        configurarLista()
        configurarEventos()
    }

    private fun inicializarViews() {
        imgProducto = findViewById(R.id.imgProducto)
        editTitulo = findViewById(R.id.editTitulo)
        editDescripcion = findViewById(R.id.editDescripcion)
        editPrecio = findViewById(R.id.editPrecio)
        editStock = findViewById(R.id.editStock)
        btnCrear = findViewById(R.id.btnCrear)
        btnActualizar = findViewById(R.id.btnActualizar)
        btnEliminar = findViewById(R.id.btnEliminar)
        btnCambiarImagen = findViewById(R.id.btnCambiarImagen)
        listProductos = findViewById(R.id.listProductos)
    }

    private fun configurarLista() {
        adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            obtenerTextoProductos()
        )
        listProductos.adapter = adapter

        listProductos.setOnItemClickListener { _, _, position, _ ->
            val producto = ProductRepository.productos[position]
            productoSeleccionado = producto

            // Mostrar datos en los campos
            editTitulo.setText(producto.nombre)
            editDescripcion.setText(producto.descripcion)
            editPrecio.setText(producto.precio.toString())
            editStock.setText("1") // aún no manejas stock en Producto.kt

            // Imagen default (aún no guardas la URI)
            imgProducto.setImageResource(R.drawable.ic_launcher_foreground)
        }
    }

    private fun configurarEventos() {

        btnCrear.setOnClickListener {
            crearProducto()
        }

        btnActualizar.setOnClickListener {
            actualizarProducto()
        }

        btnEliminar.setOnClickListener {
            eliminarProducto()
        }

        btnCambiarImagen.setOnClickListener {
            seleccionarImagen()
        }
    }

    private fun crearProducto() {
        val nombre = editTitulo.text.toString().trim()
        val descripcion = editDescripcion.text.toString().trim()
        val precioText = editPrecio.text.toString().trim()

        if (nombre.isEmpty() || descripcion.isEmpty() || precioText.isEmpty()) {
            Toast.makeText(this, "Complete todos los campos.", Toast.LENGTH_SHORT).show()
            return
        }

        val precio = precioText.toDoubleOrNull()
        if (precio == null || precio <= 0) {
            Toast.makeText(this, "Precio inválido.", Toast.LENGTH_SHORT).show()
            return
        }

        val nuevoId = ProductRepository.productos.size + 1

        val nuevoProducto = Producto(
            id = nuevoId,
            nombre = nombre,
            descripcion = descripcion,
            precio = precio
        )

        ProductRepository.productos.add(nuevoProducto)

        refrescarLista()
        limpiarCampos()

        Toast.makeText(this, "Producto creado.", Toast.LENGTH_SHORT).show()
    }

    private fun actualizarProducto() {
        val producto = productoSeleccionado ?: run {
            Toast.makeText(this, "Seleccione un producto.", Toast.LENGTH_SHORT).show()
            return
        }

        producto.nombre = editTitulo.text.toString().trim()
        producto.descripcion = editDescripcion.text.toString().trim()

        val precio = editPrecio.text.toString().trim().toDoubleOrNull() ?: run {
            Toast.makeText(this, "Precio inválido.", Toast.LENGTH_SHORT).show()
            return
        }

        producto.precio = precio

        refrescarLista()
        Toast.makeText(this, "Producto actualizado.", Toast.LENGTH_SHORT).show()
    }

    private fun eliminarProducto() {
        val producto = productoSeleccionado ?: run {
            Toast.makeText(this, "Seleccione un producto para eliminar.", Toast.LENGTH_SHORT).show()
            return
        }

        ProductRepository.productos.remove(producto)
        refrescarLista()
        limpiarCampos()

        Toast.makeText(this, "Producto eliminado.", Toast.LENGTH_SHORT).show()
    }

    private fun seleccionarImagen() {
        val intent = Intent(Intent.ACTION_GET_CONTENT)
        intent.type = "image/*"
        startActivityForResult(intent, 1001)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 1001 && resultCode == Activity.RESULT_OK) {
            imagenSeleccionada = data?.data
            imgProducto.setImageURI(imagenSeleccionada)
        }
    }

    private fun refrescarLista() {
        adapter.clear()
        adapter.addAll(obtenerTextoProductos())
        adapter.notifyDataSetChanged()
    }

    private fun obtenerTextoProductos(): List<String> {
        return ProductRepository.productos.map {
            "${it.id}. ${it.nombre} - $${it.precio}"
        }
    }

    private fun limpiarCampos() {
        editTitulo.text.clear()
        editDescripcion.text.clear()
        editPrecio.text.clear()
        editStock.text.clear()
        imgProducto.setImageResource(R.drawable.ic_launcher_foreground)
        productoSeleccionado = null
    }
}
