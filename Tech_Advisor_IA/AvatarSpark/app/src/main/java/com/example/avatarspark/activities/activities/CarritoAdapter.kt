package com.example.avatarspark.activities.activities

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.avatarspark.R
import com.google.android.material.button.MaterialButton
import java.text.NumberFormat
import java.util.Locale

class CarritoAdapter(
    private val items: List<ItemCarrito>,
    private val onDeleteClick: (ItemCarrito) -> Unit
) : RecyclerView.Adapter<CarritoAdapter.CarritoViewHolder>() {

    inner class CarritoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgProducto: ImageView = itemView.findViewById(R.id.imgProducto)
        val txtNombre: TextView = itemView.findViewById(R.id.txtNombre)
        val txtPrecio: TextView = itemView.findViewById(R.id.txtPrecio)
        val txtSubtotal: TextView = itemView.findViewById(R.id.txtSubtotal)
        val btnEliminar: MaterialButton = itemView.findViewById(R.id.btnEliminar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarritoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_carrito, parent, false)
        return CarritoViewHolder(view)
    }

    override fun onBindViewHolder(holder: CarritoViewHolder, position: Int) {
        val item = items[position]
        val producto = item.producto
        val formatoMoneda = NumberFormat.getCurrencyInstance(Locale("es", "CO"))

        holder.txtNombre.text = producto.nombre
        holder.txtPrecio.text = "${formatoMoneda.format(producto.precio)} x ${item.cantidad} unidades"

        val subtotal = producto.precio * item.cantidad
        holder.txtSubtotal.text = "Subtotal: ${formatoMoneda.format(subtotal)}"

        // Si más adelante manejas imagen:
        // holder.imgProducto.setImageResource(producto.imagenResId ?: R.drawable.ic_launcher_foreground)

        holder.btnEliminar.setOnClickListener {
            onDeleteClick(item)
        }
    }

    override fun getItemCount(): Int = items.size
}
