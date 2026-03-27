fun main(){
    for (year in 2000..2025){
        println("The year is: $year")
    }

    for (number in 100 downTo 1){
        println("Number is : $number")
    }

    var number = -20
    while (number <=20){
        println("Loop $number")
        number = number + 1
    }

    var year = 2000
    while (year <= 2025){
        println("The year is $year")
        year = year + 2
    }


    for (value in 1..10 step 1){
        println("$value * 5 = ${value * 5}")
    }


    var num = 1
    while (num <= 10){
    println("$num *5 = ${num * 5}")
    num = num + 1
    }


    val planets = arrayOf("Mercury", "Venus", "Earth", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune")
    for (planet in planets){
        println(planet)
    }
    
}