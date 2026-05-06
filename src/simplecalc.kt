import java.lang.IllegalArgumentException

fun main() {
    println("Enter first number:")
    val num1 = readLine()!!.toDouble() // Read first number from user input

    println("Enter operator (+, -, *, /):")
    val operator = readLine()!! // Read the operator from user input

    println("Enter second number:")
    val num2 = readLine()!!.toDouble() // Read second number from user input

    val result = when (operator) {
        "+" -> num1 + num2
        "-" -> num1 - num2
        "*" -> num1 * num2
        "/" -> {
            if (num2 != 0.0) {
                num1 / num2
            } else {
                "Cannot divide by zero" // Handle division by zero
            }
        }
        else -> "Invalid operator" // Handle invalid operator input
    }

    println("Result: $result") // Print the final result
}

