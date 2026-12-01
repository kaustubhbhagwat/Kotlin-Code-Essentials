fun main() {

    // let Returns Result
    var letVariable: Person4? = null /*Person4("Kasutubh","Bhagwat","Ind", 31).let { currentPerson ->

        currentPerson.lastName + currentPerson.name
    }*/
    letVariable?.let {
    }
    println(letVariable)

    // run Returns Result
    var runVariable = null /*Person4("Kasutubh","Bhagwat","Ind", 31).run {
        this.name
    }*/
        runVariable?.run {

        }

    //with Returns Result
    var withVariable =  with (Person4("Kasutubh","Bhagwat","Ind", 31)) {
        this.lastName
    }
    println(withVariable)

    //apply Returns Object
    var applyVariable =   Person4("Kasutubh","Bhagwat","Ind", 31).apply {
        this.nationality.reversed()
    }
    println(applyVariable)

    //also Returns Object
    var alsoVariable = Person4("Kasutubh","Bhagwat","Ind", 31).also { currentPerson->
        currentPerson.age
    }
    println(alsoVariable)
}


private data class Person4(val name: String ="", val lastName: String ,val nationality:String , val age: Int)