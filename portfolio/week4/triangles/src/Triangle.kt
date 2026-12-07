// COMP2850 Portfolio: Week 4
// Triangle class

import kotlin.math.sqrt

class Triangle(val sideA: Double, val sideB: Double, val sideC: Double) {
    init {
        require(sideA > 0 && sideB > 0 && sideC > 0) { "Sides must be non zero and positive" }
        require((sideA < (sideB + sideC)) && (sideB < (sideC + sideA)) && (sideC < (sideB + sideA))) {"Sides must be less than the sum of the other 2 sides"}
    }

    val perimeter = sideA + sideB + sideC
    val semiPerimeter = perimeter/2
    val area = sqrt(semiPerimeter * (semiPerimeter-sideA) * (semiPerimeter-sideB) * (semiPerimeter-sideC))

    override fun toString() = "Triangle($sideA, $sideB, $sideC)"

}