enum class Genero { M, F }

class Persona(
    var nombre: String,
    var materia: String,
    var peso: Double,
    var altura: Double,
    var edad: Int,
    var genero: Genero
) {
    fun mayorDeEdad(): Boolean = edad >= 18

    fun saludo(): String = "Hola $nombre"

    fun genero(): String = when (genero) {
        Genero.M -> "Masculino"
        Genero.F -> "Femenino"
    }

    fun MostrarDatos() {
        println("${saludo()}, genero: ${genero()}, peso: $peso, altura: $altura, edad: $edad, Mayor de edad?: ${mayorDeEdad()} \n$materia")
    }
}

fun main() {
    val persona = Persona(
        nombre = "Fernando Sejas",
        materia = "Aplicaciones moviles",
        peso = 80.5,
        altura = 1.75,
        edad = 20,
        genero = Genero.M
    )
    persona.MostrarDatos()
}