import org.example.IntegerDetector.IntegerDetector
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class IntegerDetectorTest {
    private val detector = IntegerDetector()

    @Test
    fun testValidIntegers() {
        assertTrue(detector.detect("1"))
        assertTrue(detector.detect("123456"))
        assertTrue(detector.detect("9"))
    }

    @Test
    fun testInvalidIntegers() {
        assertFalse(detector.detect("0123"))
        assertFalse(detector.detect("0"))
        assertFalse(detector.detect("12a3"))
        assertFalse(detector.detect(""))
        assertFalse(detector.detect(" 123"))
    }
}
