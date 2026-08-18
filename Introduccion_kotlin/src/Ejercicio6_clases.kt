import kotlin.random.Random
data class Employee(val nombre: String, var salary: Int)

data class Person(val name: Name, val address: Address, val ownsAPet: Boolean = true)
data class Name(val ape1: String, val ape2: String)
data class Address(val direccion: String, val city: City)
data class City(val n: String, val pais: String)

data class Empleado(val name: String, var salary: Int)
class empleadoRandom(var minSalary: Int, var maxSalary: Int) {
    val nombres = listOf("Montse", "Dafne", "Miriam", "Alex", "Ricardo", "Jonathan")
    fun generateEmployee() =
        Employee(nombres.random(),
            Random.nextInt(from = minSalary, until = maxSalary))}

    fun main() {
        //Ejercicio 1
        println("Ejercicio 1")
        val emp = Employee("Mary", 20)
        println(emp)
        emp.salary += 10
        println(emp)

        //Ejercicio 2
        val person = Person(
            Name("John", "Smith"),
            Address("123 Fake Street", City("Springfield", "US")),
            ownsAPet = false
        )

        //Ejercicio 3
        println("\nEjercicio 3")
        val empGen = empleadoRandom(10, 30)
        println(empGen.generateEmployee())
        println(empGen.generateEmployee())
        println(empGen.generateEmployee())
        empGen.minSalary = 50
        empGen.maxSalary = 100
        println(empGen.generateEmployee())

    }