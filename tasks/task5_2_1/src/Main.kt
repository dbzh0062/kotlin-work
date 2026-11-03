// Task 5.2.1: main program
fun main(args: Array<String>)
{
    var radius = args[0].toDouble()
    var area = circleArea(radius)
    var perimeter = circlePerimeter(radius)
    println("Area = %.4f".format(area))
    println("Perimeter = %.4f".format(perimeter))
}