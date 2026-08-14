data class Producto(
    val nombre: String,
    val categoria: String,
    val precio: Int,
    val stock: Int,
)


fun Producto?.obtenerInfo() {
    this?.let {
        println("${it.nombre} de la categoria ${it.categoria}, de precio ${it.precio}, y con un stock de ${it.stock}")
    } ?: println("No es posible obtener info del producto solicitado")
}



private fun analizarProductos(
    productos: List<Producto>,
    criterio: (Producto) -> Boolean
): List<Producto> {
    return productos.filter { criterio(it) }
}


private fun productosDisponibles(productos: List<Producto>): List<Producto> {
    return analizarProductos(productos) {
        it.stock > 0 }
}


private fun productosCostosos(productos: List<Producto>): List<Producto> {
    return analizarProductos(productos) {
        it.precio > 100000 }
}

fun List<Producto>.imprimirResultado(titulo: String) {
    println("---- $titulo ----")
    if (this.isEmpty()) {
        println("No hay productos.")
    } else {
        this.forEach {
            println("${it.nombre} | categoria: ${it.categoria} | precio: ${it.precio} | stock: ${it.stock}")
        }
    }
}
enum class busqueda {NOMBRE, CATEGORIA, PRECIO }
fun main() {
    val productos = listOf(
        Producto(nombre = "Nescafe Tradicional", categoria = "Comestible", precio = 9800, stock = 10),
        Producto(nombre = "Papas Margarita de Limon", categoria = "Comestible", precio = 2500, stock = 50),
        Producto(nombre = "Panela en polvo Panelin", categoria = "Comestible", precio = 4900, stock = 20),
        Producto(nombre = "Helado Popsy vainilla 450g", categoria = "Comestible", precio = 40000, stock = 0),
        Producto(nombre = "PlayStation5 con lector", categoria = "Electrodomestico", precio = 2200000, stock = 3),
        Producto(nombre = "Assassins Creed Odyssey Deluxe fisico", categoria = "Accesorio", precio = 180000, stock = 10)
    )





    productosDisponibles(productos).imprimirResultado("Productos disponibles")
    println()
    productosCostosos(productos).imprimirResultado("Productos costosos")
    println()


    val categoria = "Comestible"
    analizarProductos(productos) { it.categoria == categoria }
        .imprimirResultado("Productos de categoria: $categoria")

    println()


    val primerProducto: Producto? = productos.firstOrNull { it.nombre.contains("PlayStation") }
    primerProducto.obtenerInfo()


}
