fun main(){
    fun subtractNumbers(a:Int, b:Int){
        val sub = a -b
        println("The subtraction of the numbers is: $sub")
    }
    subtractNumbers(12, 10)

    fun multiplyNum(c:Int, d:Int){
        val product= c * d
        println("The multiplication of the numbers is : $product")
    }
    multiplyNum(12, 13)

    fun divideNum(e: Double, f:Double){
        val division = e/f
        println("The division of the numbers is: $division")
    }
    divideNum(14.5, 2.5)

    fun simpleInterest(g:Double, h:Double, i:Double){
        val simpleinterest = g * h * i
        println("The simple interest of the number is: $simpleinterest")     
    }
    simpleInterest(10000.4, 1.5, 1.9)

    fun bmi(j:Int, k:Int){
        val bmi = j * k/2
        println("The bmi is: $bmi")
    }
    bmi(78, 150)

    fun areaCircle(l:Double, m:Double){
        val area = l * m * m
        println("The area of the circle is $area")
    }
    areaCircle(3.142, 4.5)

    fun areaTriangle(n:Int, p:Int){
        val q = n * p/2
        println("The area of the triangle is: $q")
    }
    areaTriangle(40,12)
}