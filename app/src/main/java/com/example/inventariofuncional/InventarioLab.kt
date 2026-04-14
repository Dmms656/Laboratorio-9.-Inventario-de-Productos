package com.example.inventariofuncional

// 1. Data class Producto
data class Producto(
    val nombre: String,
    val precio: Double,
    val categoria: String
)

// 2. Función de orden superior: procesar lista con lambda
fun procesarProductos(
    productos: List<Producto>,
    accion: (Producto) -> Unit
) {
    for (producto in productos) {
        accion(producto)
    }
}

// 3. Función inline: filtrar productos según criterio
inline fun filtrarProductos(
    productos: List<Producto>,
    criterio: (Producto) -> Boolean
): List<Producto> {
    val resultado = mutableListOf<Producto>()
    for (producto in productos) {
        if (criterio(producto)) {
            resultado.add(producto)
        }
    }
    return resultado
}

// 4. Función de extensión: validar nombre
fun Producto.nombreValido(): Boolean {
    return this.nombre.isNotBlank() && this.nombre.length >= 3
}

// 5. Función de extensión: verificar si el precio supera un umbral
fun Producto.superaPrecio(umbral: Double): Boolean {
    return this.precio > umbral
}

// 6. Propiedad de extensión: determinar si es caro o económico
val Producto.tipoPrecio: String
    get() = if (this.precio > 50.0) "Caro" else "Económico"

// 7. función de extensión: determinar si es premium
fun Producto.esPremium(): Boolean {
    return this.categoria.equals("Premium", ignoreCase = true)
}

// 8. Función principal
fun ejecutarInventario() {

    // Lista de productos
    val productos = listOf(
        Producto("Laptop Gamer", 1200.0, "Premium"),
        Producto("Mouse", 25.0, "Tecnología"),
        Producto("Silla Ejecutiva", 180.0, "Premium"),
        Producto("Cuaderno", 5.0, "Oficina"),
        Producto("Monitor", 300.0, "Tecnología")
    )

    println("LISTA COMPLETA DE PRODUCTOS")
    procesarProductos(productos) { producto ->
        println(
            "Nombre: ${producto.nombre}, Precio: ${producto.precio}, Categoría: ${producto.categoria}"
        )
    }

    println("\nPRODUCTOS CAROS (>100)")
    val productosCaros = filtrarProductos(productos) {
        it.superaPrecio(100.0)
    }

    procesarProductos(productosCaros) { producto ->
        println("Nombre: ${producto.nombre}, Precio: ${producto.precio}")
    }

    println("\nPRODUCTOS DE TECNOLOGÍA")
    val tecnologia = filtrarProductos(productos) {
        it.categoria.equals("Tecnología", ignoreCase = true)
    }

    procesarProductos(tecnologia) { producto ->
        println("Nombre: ${producto.nombre}, Categoría: ${producto.categoria}")
    }

    println("\nVALIDACIÓN DE NOMBRES")
    procesarProductos(productos) { producto ->
        println("Producto: ${producto.nombre} -> Nombre válido: ${producto.nombreValido()}")
    }

    println("\nTIPO DE PRECIO")
    procesarProductos(productos) { producto ->
        println("Producto: ${producto.nombre} -> ${producto.tipoPrecio}")
    }

    println("\nPRODUCTOS PREMIUM")
    val productosPremium = filtrarProductos(productos) {
        it.esPremium()
    }

    procesarProductos(productosPremium) { producto ->
        println(
            "Nombre: ${producto.nombre}, Precio: ${producto.precio}, Categoría: ${producto.categoria}"
        )
    }
}