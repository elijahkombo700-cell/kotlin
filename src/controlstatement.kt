fun main() {

    print("Enter number:")
    val num=readln().toInt()

    if (num%2==0){
        println("Even number")
    }
    else{
        println("Odd number")
    }
    println("Enter age:")
    val age=readln().toInt()
    if (age>=18){
        println("Elligible to vote")
    }
    else{
        println(" Not Elligible to vote")
    }

}