fun main() {

    print("Enter first number:")
    val num1=readln().toInt()

    print("Enter second number:")
    val num2=readln().toInt()

    print("Enter third number:")
    val num3=readln().toInt()

    if (num1>num2 && num1>num3){
        println("The largest number is $num1")
    }
    else if(num2>num1 && num2>num3){
        println("The largest number is $num2")
    }
    else if(num3>num1 && num3>num2){
        println("The largest number is $num3")
    }




}