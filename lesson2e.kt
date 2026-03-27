fun main() {
    // when statements in Kotlin
    var marks:Int = 9
    when (marks) {
        in 0..20 -> println("You have $marks: You failed")
        in 21..40 -> println("You have $marks:Below Average")
        in 41..60 -> println("You have $marks: Average")
        in 61..80 -> println("You have $marks:Above Average")
        in 81..100 -> println("You have $marks:You Passed")
        else -> println("Invalid Marks")
    }
}