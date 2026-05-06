open class Animal{
    fun eat(){
        println("This animal eats food")
    }

}
class Cat:Animal(){
    fun meow(){
        println("Cats meow")
    }
}

fun main() {
    val cat1=Cat()
    cat1.eat()
    val cat2=Cat()
    cat2.meow()
}