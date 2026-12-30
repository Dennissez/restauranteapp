package com.restauranteapp.modelo

// Guarda los platillos de la mesa y calcula los montos
class CuentaMesa constructor(val mesa: Int) {

    private val _items: MutableList<ItemMesa> = mutableListOf()
    var aceptaPropina: Boolean = true

    // Agrega un platillo indicando su cantidad
    fun agregarItem(itemMenu: ItemMenu, cantidad: Int) {
        _items.add(ItemMesa(itemMenu, cantidad))
    }

    // Agrega un platillo que ya trae su cantidad
    fun agregarItem(itemMesa: ItemMesa) {
        _items.add(itemMesa)
    }

    // Suma los subtotales de los platillos
    fun calcularTotalSinPropina(): Int {
        return _items.sumOf { it.calcularSubtotal() }
    }

    // 10% del total, o cero si no quiere propina
    fun calcularPropina(): Int {
        if (aceptaPropina) {
            return calcularTotalSinPropina() * 10 / 100
        }
        return 0
    }

    // Total de la comida más la propina
    fun calcularTotalConPropina(): Int {
        return calcularTotalSinPropina() + calcularPropina()
    }
}