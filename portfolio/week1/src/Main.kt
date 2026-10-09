// COMP2850 Portfolio: Week 1
// Program to compute area of a triangle

import kotlin.math.sqrt
import kotlin.system.exitProcess



fun main(args: Array<String>){
    if (args.size < 3){
        println("Error: values for a, b, c required on command line")
        exitProcess(1)
    }

    var arg0 = args[0].toDouble()
    var arg1 = args[1].toDouble()
    var arg2 = args[2].toDouble()

    val sperimeter = (arg0 + arg1 + arg2) / 2

    var t = sperimeter * (sperimeter - arg0) * (sperimeter - arg1) * (sperimeter - arg2)

    val area = Math.sqrt(t)

    println("Area = ${String.format("%.5f", area)}")
}