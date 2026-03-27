fun main(){
    val points = 999
    if (points >= 0 && points <=100){
        println("You do not qualify")
    }
    else if (points >100 && points <=400){
        println("You Win a Smartphone")
    }
    else if(points >400 && points <= 1000){
        println("You win a Laptop")
    }
    else if (points >=1000){
        println("You win a trip to Canada")
    }
    else{
        println("Invalid points")
    }

    val income = 78900
    if (income >0 && income <6000){
        println("Your Monthy Contribution is 150")
    }
    else if (income >=6000 && income <=7999){
        println("Your Monthy Contribution is 300")
    }
    else if (income >=8000 && income <=11999){
        println("Your Monthy Contribution is 400")
    }
    else if (income >=12000 && income <=14999){
        println("Your Monthy Contribution is 500")
    }
    else if (income >=15000 && income <=19999){
        println("Your Monthy Contribution is 600")
    }
    else if (income >=20000 && income <=24999){
        println("Your Monthy Contribution is 750")
    }
    else if (income >=25000 && income <=29999){
        println("Your Monthy Contribution is 850")
    }
    else if (income >=30000 && income <=49999){
        println("Your Monthy Contribution is 1000")
    }
    else if (income >=50000 && income <=99999){
        println("Your Monthy Contribution is 1500")
    }
    else if (income >=100000){
        println("Your Monthy Contribution is 2000")
    }
    else {
        println("Invalid income")
    }



    var year = 2025
     when {
        (year % 4 == 0) -> println("$year is a leap year")
        else -> println("$year is not a leap year")
    }



    val n:Int = 400
    if (n % 2 == 0){
        println("$n is an even number")
    }
    else{
        println("$n is an odd number")
    }

    val planets 
}