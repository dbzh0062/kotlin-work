// COMP2850 Portfolio: Week 2
// Functions for working with triangle geometry

import kotlin.math.sqrt

typealias Triangle = Triple<Double,Double,Double>

// Add isValidTriangle() and triangleArea() functions here
fun isValidTriangle(sides:Triangle): Boolean {

    if (sides.first <= 0 || sides.second <= 0 || sides.third <= 0){
        return false
    }

    if(sides.first >= (sides.second + sides.third)){
        return false
    }
    if(sides.second >= (sides.first + sides.third)){
        return false
    }
    if(sides.third >= (sides.second + sides.first)){
        return false
    }
    return true
}

fun triangleArea(sides:Triangle): Double {

    if(isValidTriangle(sides)){
        val semiperimeter = (sides.first + sides.second + sides.third) / 2

        val area = sqrt(semiperimeter * (semiperimeter-sides.first) * (semiperimeter-sides.second) * (semiperimeter-sides.third))

        return area
    }
    else{
        throw IllegalArgumentException()
    }

}

