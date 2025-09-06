var nombre: String = "Fernando Sejas"
var materia: String = "Aplicaciones Moviles"
val peso = 80.5
val altura: Double = 1.75
val edad = 20
val edadpar: Boolean = edad % 2 == 0
enum class genero {M , F}
val generoM = genero.M

fun main() {
    println("Hola $nombre, genero: $generoM, peso: $peso, altura: $altura, edad: $edad, La edad es par?: $edadpar \n$materia")
}