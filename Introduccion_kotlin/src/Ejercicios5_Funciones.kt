import kotlin.math.PI
import kotlin.system.exitProcess

fun circleArea(r: Int): Double{
    return PI * r *r
}

fun circleArea2(r: Int) = PI *r*r

fun intervalInSeconds(hours: Int=0, minutes: Int=0, seconds: Int=0) =
    ((hours * 60) + minutes) * 60 + seconds

fun repeatN(n: Int, action: () -> Unit) {
    for (i in 1..n)
        action()
}

fun main(){
    //Ejercicios funciones
    //1
    println("Ejercicios de funciones")
    println("Ejercicio 1")
    println(circleArea(2))
    println()
    //ejercicio 2
    println("Ejercicio 2")
    println(circleArea2(2))

    //Ejercicio 3
    println("\n Ejercicio 3")
    println(intervalInSeconds(1, 20, 15))
    println(intervalInSeconds(minutes = 1, seconds = 25))
    println(intervalInSeconds(hours = 2))

    //Ejercicios expresiones lambda
    println("\nExpresiones lambda")
    println("Ejercicio 1")
    val actions = listOf("title", "year", "author")
    val prefix = "https://example.com/book-info"
    val id = 5
    val urls = actions.map { x -> "$prefix/$id/$x" }
        println(urls)


    println("\n Ejercicio 2")
    repeatN(5){
        println("Hola")
    }



}