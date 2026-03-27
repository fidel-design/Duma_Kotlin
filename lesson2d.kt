fun main() {
    val number = 90
    if (number >= 0 && number <=20){
        println("You failed")
    }
    else if (number >20 && number <= 40){
        println("Below average")
    }
    else if (number >40 && number <=60){
        println("Average")
    }
    else if (number > 60 && number <= 80){
        println("Above average")
    }
    else if (number >80 && number <= 100){
        println("You passed")
    }
    else{
        println("Invalid marks")
    }
}