package com.example.restaurante.modelo

// Representa un plato del menú del restaurante.
// Se usa data class, Guía 1 pág. 28-29, porque su función es guardar datos.
// Se usan val porque el nombre y precio no cambian.
data class ItemMenu(
    val nombre: String,
    val precio: Int
)