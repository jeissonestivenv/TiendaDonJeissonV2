package com.example.avatarspark.activities.activities

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.avatarspark.R
import com.google.android.material.button.MaterialButton

class ProductAdapter(
    private val products: List<Producto>,
    private val onAddToCartClicked: (Producto) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    class ProductViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.txtProductName)
        val price: TextView = view.findViewById(R.id.txtProductPrice)
        val image: ImageView = view.findViewById(R.id.imgProductItem)
        val btnAdd: MaterialButton = view.findViewById(R.id.btnAddToCart)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(view)
    }

    override fun getItemCount() = products.size

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = products[position]

        holder.name.text = product.nombre
        holder.price.text = String.format("Precio: $%.2f", product.precio)

        holder.btnAdd.setOnClickListener {
            onAddToCartClicked(product)
        }

        // Imagen por defecto si no tienes imágenes configuradas
        holder.image.setImageResource(R.drawable.ic_launcher_foreground)
    }
}
