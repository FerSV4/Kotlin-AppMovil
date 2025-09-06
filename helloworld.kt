fun saludar(nombreCompleto: String, saludo: String = "Hola,") {
    println("$saludo $nombreCompleto")
}

fun Genero(genero: String): String = "Genero: $genero"

fun main() {
    saludar(nombreCompleto = "Fernando Sejas") //Hola, Fernando Sejas
    println(Genero("Masculino")) //Genero: Masculino
}
