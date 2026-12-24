package com.example.restaurante.modelo

// Representa la cuenta completa de una mesa.
// Guarda una lista de ItemMesa y calcula el total.
class CuentaMesa {

    // Lista donde se van agregando los pedidos
    // MutableList porque se le agregan y quitan elementos
    private val items: MutableList<ItemMesa> = mutableListOf()

    // Agrega un plato a la cuenta
    // Si el plato ya existe, solo aumenta la cantidad
    fun agregarItem(itemMenu: ItemMenu, cantidad: Int) {
        // Busca si ya está ese plato en la lista
        val existente = items.find { it.itemMenu.nombre == itemMenu.nombre }
        if (existente != null) {
            existente.cantidad += cantidad
        } else {
            items.add(ItemMesa(itemMenu, cantidad))
        }
    }

    // Entrega la lista para mostrarla en pantalla
    fun obtenerItems(): List<ItemMesa> {
        return items
    }

    // Suma todos los subtotales
    fun calcularTotal(): Int {
        var total = 0
        for (item in items) {
            total += item.calcularSubtotal()
        }
        return total
    }
}