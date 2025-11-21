package com.example.avatarspark.activities.activities

import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import com.example.avatarspark.R
import com.google.android.material.button.MaterialButton
import java.text.NumberFormat
import java.util.Locale

class CarritoUser : AppCompatActivity() {

    private lateinit var rvCarrito: RecyclerView
    private lateinit var txtTotalValor: TextView
    private lateinit var btnFinalizarCompra: MaterialButton
    private lateinit var txtVolverCarrito: TextView
    private lateinit var carritoAdapter: CarritoAdapter // El adaptador que acabamos de crear

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_carrito) // Usar el nuevo layout

        // 1. Enlazar Views
        rvCarrito = findViewById(R.id.rvCarrito)
        txtTotalValor = findViewById(R.id.txtTotalValor)
        btnFinalizarCompra = findViewById(R.id.btnFinalizarCompra)
        txtVolverCarrito = findViewById(R.id.txtVolverCarrito)

        // 2. Configurar el RecyclerView
        configurarRecyclerView()

        // 3. Configurar eventos
        btnFinalizarCompra.setOnClickListener {
            finalizarCompra()
        }

        txtVolverCarrito.setOnClickListener {
            onBackPressed()
        }
    }

    // Al volver a la actividad, recargamos el carrito (por si se eliminó algo)
    override fun onResume() {
        super.onResume()
        actualizarCarrito()
    }

    private fun configurarRecyclerView() {
        // Inicializar el adaptador con la lista del Singleton y la función de click
        carritoAdapter = CarritoAdapter(CarritoManager.itemsCarrito) { itemAEliminar ->
            // Acción al hacer clic en el botón de eliminar de una fila
            eliminarItem(itemAEliminar)
        }
        rvCarrito.adapter = carritoAdapter
        // El LayoutManager ya está definido en el XML (LinearLayoutManager)

        actualizarCarrito()
    }

    private fun eliminarItem(item: ItemCarrito) {
        CarritoManager.eliminarProducto(item.producto.id)
        Toast.makeText(this, "${item.producto.nombre} eliminado", Toast.LENGTH_SHORT).show()

        // Refrescar el RecyclerView y el total
        actualizarCarrito()
    }

    private fun actualizarCarrito() {
        // 1. Notificar al adaptador que la lista de datos ha cambiado
        carritoAdapter.notifyDataSetChanged()

        // 2. Actualizar el Total
        val total = CarritoManager.calcularTotal()
        val formatoMoneda = NumberFormat.getCurrencyInstance(Locale("es", "CO")) // O tu formato local
        txtTotalValor.text = formatoMoneda.format(total)

        if (total == 0.0) {
            btnFinalizarCompra.isEnabled = false
            Toast.makeText(this, "El carrito está vacío.", Toast.LENGTH_LONG).show()
        } else {
            btnFinalizarCompra.isEnabled = true
        }
    }

    private fun finalizarCompra() {
        val total = CarritoManager.calcularTotal()
        Toast.makeText(this, "¡Compra Finalizada! Total pagado: $${String.format("%.2f", total)}", Toast.LENGTH_LONG).show()

        // Lógica: Vaciar el carrito y terminar la actividad
        (CarritoManager.itemsCarrito as MutableList).clear() // Casteo para poder usar clear() en la lista interna
        finish()
    }
}