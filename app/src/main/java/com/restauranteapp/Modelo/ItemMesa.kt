package com.restauranteapp.modelo

// Platillo pedido por la mesa y su cantidad
class ItemMesa constructor(val itemMenu: ItemMenu, cant: Int) {

    var cantidad: Int = cant

    // Cantidad por el valor unitario del plato
    fun calcularSubtotal(): Int {
        return cantidad * itemMenu.precio.toInt()
    }
}