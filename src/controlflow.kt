fun main() {

    print("Enter marks:")
    val marks=readln().toInt()

    if(marks>=80 && marks<=100){
        println("Distinction")
    }
    else if(marks>=60 && marks<80){
        println("Credit")
    }
    else if(marks in 40 .. 60){
        println("pass")
    }
    else{
        println("Fail")
    }



}