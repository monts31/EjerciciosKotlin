import kotlin.random.Random
fun main(){
    println("Ejercicios de condicionales")
    //Práctica de expresiones condicionales
    // Ejercicio 1
    println("Ejercicio 1")
    val primerResultado = Random.nextInt(6);
    val segundoResultado = Random.nextInt(6);
    println("$primerResultado , $segundoResultado")
    if(primerResultado == segundoResultado){
        println("You win :)")
    }else{
        println("You lose :(")
    }

    //Ejercicio 2
    println("Ejercicio 2")
    val boton = "X"
    val botonAccion = when (boton){
        "A" -> "Si"
        "B" -> "No"
        "X" -> "Menu"
        "Y" -> "Nada"
        else -> "No hay otra funcion"
    }
    println(botonAccion)

    //Ejercicios de bucles
    //Ejercicio 1 - while
    println()
    println("Ejercicios de bucles")
    println("Ejercicio 1 - while")
    var pizzaSlices = 0
    // Start refactoring here
    pizzaSlices++
   while(pizzaSlices < 8) {
        println("There's only $pizzaSlices slice/s of pizza :(")
        pizzaSlices++
    }
    // End refactoring here
    println("There are $pizzaSlices slices of pizza. Hooray! We have a whole pizza! :D")

    println("\n Ejercicio 1 con do-while")
    pizzaSlices++
    do {
        println("There's only $pizzaSlices slice/s of pizza :(")
        pizzaSlices++
    }while (pizzaSlices < 8)
    println("There are $pizzaSlices slices of pizza. Hooray! We have a whole pizza! :D")

    println("\n Ejercicio 2")
    var n = 1;
    while (n<=100){
        if(n % 3 == 0 && n % 5 == 0)
            println("fizzbuzz")
        else if(n % 3 == 0)
            println("fizz")
        else if(n % 5 == 0)
            println("buzz")
        else
            println(n)
        n++
    }

    println("\n Ejercicio 3")
    val words = listOf("dinosaur", "limousine", "magazine", "language")
    for (word in words){
        if(word.startsWith('l'))
            println(word)
    }



}