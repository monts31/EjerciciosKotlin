fun main(){
    //Ejercicio 1 listas
    val greenNumbers = listOf(1, 4, 23)
    val redNumbers = listOf(17, 2)
    val verde = greenNumbers.count()
    val rojos = redNumbers.count()
    val total = verde + rojos
    println("$total")

    //Ejercicio 2 set
    val SUPPORTED = setOf("HTTP", "HTTPS", "FTP")
    val requested = "smtp"
    val isSupported = requested.uppercase() in SUPPORTED
    println("Support for $requested: $isSupported")

    //Ejercicio 3 maps
    val number2word = mapOf(1 to "uno", 2 to "dos", 3 to "3")
    val n = 2
    println("$n is spelled as '${number2word[n]}'")


}