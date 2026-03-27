fun main(){
    addNumbers()
    subtractNumbers()
    multiplyNum()
    divideNum()
    modulusNum()
    simpleInterest()
    bmi()
    areaCircle()
    areaTriangle()
}

fun addNumbers(){
    val num1 = 6.8
    val num2 = 6.2
    val answer = num1 + num2
    println("The answer is : $answer")
}

fun subtractNumbers(){
    val n1 = 70
    val n2 = 30
    val sub = n1 - n2
    println("The subtarction is: $sub")
}

fun multiplyNum(){
    val v1 = 20
    val v2 = 30
    val product = v1 * v2
    println("The product is: $product")
}

fun divideNum (){
    val d1 = 144
    val d2 = 12
    val division = d1 /d2
    println("The division is: $division")
}

fun modulusNum (){
    val m1 = 1200
    val m2 = 100
    val modulus = m1 % m2
    println("The modulus is: $modulus")
}

fun simpleInterest (){
    val p = 10000.0
    val r = 1.2
    val t = 2.5
    val simpleInterest = p * r * t
    println("The simpleinterest is : $simpleInterest")
}

fun bmi(){
    val w = 100
    val h = 176
    val bmi = w * h/2
    println("The BMI is : $bmi")
}

fun areaCircle (){
    val pie = 3.142
    val r = 12.4
    val area = pie * r * r
    println("The area of the circle is : $area")
}

fun areaTriangle(){
    val base = 12
    val height = 20
    val areat = base * height/2
    println("The area of the triangle is: $areat")
}