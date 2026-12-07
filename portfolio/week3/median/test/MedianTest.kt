import io.kotest.assertions.throwables.shouldThrow
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.floats.plusOrMinus
import io.kotest.matchers.shouldBe

class MedianTest : StringSpec({

    val tolerance = 0.0001f

    "Median of an empty list throws an exception" {
        shouldThrow<IllegalArgumentException> {
            median(listOf())
        }
    }

    "Median of a one-element list is that element" {
        median(listOf(3.7f)) shouldBe (3.7f plusOrMinus tolerance)
    }

    "Median of a two-element list is the average of both" {
        median(listOf(1.0f, 4.0f)) shouldBe (2.5f plusOrMinus tolerance)
    }

    "Median of a three-element list is the middle element" {
        median(listOf(2.5f, 1.0f, 7.0f)) shouldBe (2.5f plusOrMinus tolerance)
    }

    "Median of a four-element list is the average of the middle two" {
        median(listOf(1.0f, 4.0, 2.0f, 9.0f)) shouldBe (3.0f plusOrMinus tolerance)
    }
})