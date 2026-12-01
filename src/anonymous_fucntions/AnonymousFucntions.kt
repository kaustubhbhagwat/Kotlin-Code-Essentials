package anonymous_fucntions

// 1- With Parameters and Return Value:
val myVariable: (a: String, b: String) -> String = fun(a, b): String {
        return "$a $b"
    }

// 2- With Parameters and No Return Value:

val myVariable2: (a:String,b:String) -> Unit = fun(a,b){
    println("$a $b")
}

// 3- No Parameters and No Return Value:
val myVariable3 = fun():Unit{
    println("No parameters , No Return Value")
}

// 4- No Parameters and Return Value:

val myVariable4 = fun() :String{
    return "Hi"
}

val calculateGrade = { grade: Int ->
    when(grade){
        in 0.. 50 -> "Fail"
        in 50.. 70 -> "Pass"
        else -> "Excellent"
    }

}

val array = arrayOf(1, 2, 3, 4, 5, 6)

fun main() {
    println(myVariable("Kaustubh","Bhagwat"))
    myVariable2("Kaustubh","Bhagwat")
    myVariable3()
    println(myVariable4())
    println(calculateGrade(1))
    println(calculateGrade(51))
    println(calculateGrade(71))
    array.forEach{ println(it * 4) }
}

