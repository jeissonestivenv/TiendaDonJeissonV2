// CatalogoManager.kt

package com.example.avatarspark.activities.activities

// Necesita Producto.kt y CarritoManager.kt en el mismo paquete para funcionar.

object CatalogoManager {
    // Definición de todo el catálogo estático
    val listaProductos: List<Producto> = listOf(
        Producto(1, "Laptop HP Envy 14”", "Intel i7 • 16 GB RAM • SSD 512 GB", 1250.00),
        Producto(2, "Mouse Gamer Razer Basilisk V3", "11 botones programables • RGB • Sensor 26K DPI", 75.50),
        Producto(3, "Teclado Mecánico HyperX Alloy", "Switches Red • RGB • TKL", 99.99),
        Producto(4, "Monitor Curvo Samsung 34\"", "UltraWide • 144Hz • 1ms", 580.00),
        // Agrega el resto de tus productos aquí...
    )

    fun getProductoPorId(id: Int): Producto? {
        return listaProductos.find { it.id == id }
    }
}