fun main() {
    var myarr=arrayOf("Kenya","Tanzania","Uganda","Somalia","Ethiopia")
    println("I was born i n ${myarr[3]}")
    //var mynum=arrayOf(4,12,8.1,0,45,23,-9)
   // println(mynum)

    // range in kotlin
    println("Number range:")
    for (num in 1..5){
        print(num)
    }

    println("Character range:")
    for (chr in 'a'..'z'){
        print(chr)
    }


}