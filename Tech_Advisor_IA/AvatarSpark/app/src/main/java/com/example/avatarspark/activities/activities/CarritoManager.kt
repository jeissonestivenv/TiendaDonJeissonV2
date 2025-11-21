package com.example.avatarspark.activities.activities

object CarritoManager {

    val itemsCarrito = mutableListOf<ItemCarrito>()

    fun agregarProducto(producto: Producto, cantidad: Int = 1) {
        val existente = itemsCarrito.find { it.producto.id == producto.id }
        if (existente != null) {
            existente.cantidad += cantidad
        } else {
            itemsCarrito.add(ItemCarrito(producto, cantidad))
        }
    }

    fun disminuirCantidad(productoId: Int) {
        val item = itemsCarrito.find { it.producto.id == productoId }
        if (item != null) {
            if (item.cantidad > 1) {
                item.cantidad--
            } else {
                itemsCarrito.remove(item)
            }
        }
    }

    fun eliminarProducto(productoId: Int) {
        val item = itemsCarrito.find { it.producto.id == productoId }
        if (item != null) {
            itemsCarrito.remove(item)
        }
    }

    fun vaciarCarrito() {
        itemsCarrito.clear()
    }

    fun calcularTotal(): Double {
        return itemsCarrito.sumOf { it.producto.precio * it.cantidad }
    }
}
