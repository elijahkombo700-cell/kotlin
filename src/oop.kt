class Person(val name:String,var age:Int){
    fun Introduce(){
        println("Hi, my name is $name and I am $age years old")
    }

}

fun main() {
    val myobject=Person("Elijah",18)
    myobject.Introduce()
    val myobject2=Person("David",20)
}