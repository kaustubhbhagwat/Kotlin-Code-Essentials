fun main() {
    val name:String? = "Kotlin"
    name?.let {
        println("The length is ${it.length}")
    }

    val u1 =   User3("Tom")
    val u2 =   User3("Tom")

    val list = listOf(1,2,3)



    println(u1===u2)
}

data class User3(
    val name: String
)
