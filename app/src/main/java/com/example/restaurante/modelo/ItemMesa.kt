package com.example.restaurante.modelo

// Representa un plato pedido en la mesa, con su cantidad.
// Tiene el plato (ItemMenu) y cuántos pidieron.
class ItemMesa(
    val itemMenu: ItemMenu,
    var cantidad: Int
) {
    // Calcula el subtotal: cantidad x precio unitario
    // Ej: 3 x 12000 = 36000
    fun calcularSubtotal(): Int {
        return cantidad * itemMenu.precio
    }
}