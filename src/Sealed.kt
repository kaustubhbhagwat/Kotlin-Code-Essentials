import Subscription
import lambdas.add

fun main() {

    val tile: Tile = Red("Mushroom", 25)
    val tile2 = Red("Fire",30)


    val tileObj: Tile = Red("Mushroom", 25)

    val points = when(tile){
        is Red-> tile.points * 2
        is Blue-> tile.points * 5
    }
    println(points)

    val sub  = Regular("Kaustubh",10)
    val sub2  = Premium(true)
    val sub3  = Admin(false)

    getSubscriptionDetails(sub)
    getSubscriptionDetails(sub2)
    getSubscriptionDetails(sub3)

}

sealed class Tile
class Red(val type: String, val points: Int) : Tile()
class Blue(val points: Int) : Tile()


sealed class Subscription
class Regular(val userName:String, val maxUsers:Int) : Subscription()
class Premium(val isPremium: Boolean) :Subscription()
class Admin(val isAdmin: Boolean): Subscription()


fun getSubscriptionDetails(s: Subscription){
    when(s){
        is Regular -> println("is Regular ${s.maxUsers}  ${s.userName}")
        is Premium -> println("Member is ${s.isPremium}")
        is Admin -> println("Member is ${s.isAdmin}")
    }
}