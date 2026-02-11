
// The integer contains the following types: Byte, Short, Int, Long

fun main(args : Array<String>) {
    var myinteger: Int = 100
    println("My integer value is: ${myinteger}")

    var mylong = 100L
    println("My long value is: ${mylong}")

    val b1: Byte = Byte.MIN_VALUE
    val b2: Byte = Byte.MAX_VALUE
    println("The smallest value of Byte is: " +b1)
    println("The largest value of Byte is: " +b2)

    val s1: Short = Short.MIN_VALUE
    val s2: Short = Short.MAX_VALUE
    println("The smallest value of Short is: " +s1)
    println("The largest value of Short is: " +s2)

    val i1: Int = Int.MIN_VALUE
    val i2: Int = Int.MAX_VALUE
    println("The smallest value of Int is: " +i1)
    println("The largest value of Int is: " +i2)

    val l1: Long = Long.MIN_VALUE
    val l2: Long = Long.MAX_VALUE
    println("The smallest value of Long is: " +l1)
    println("The largest value of Long is: " +l2)

}