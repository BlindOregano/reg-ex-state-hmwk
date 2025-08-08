import org.example.FloatDetector.FloatDetector
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class FloatDetectorTest {
    private val detector = FloatDetector()

    @Test
    fun testValidFloats() {
        assertTrue(detector.detect("1.0"))
        assertTrue(detector.detect("0.123"))
        assertTrue(detector.detect(".9"))
        assertTrue(detector.detect("123.456789"))
    }

    @Test
    fun testInvalidFloats() {
        assertFalse(detector.detect("123"))         // no dot
        assertFalse(detector.detect("0123.45"))     // leading 0
        assertFalse(detector.detect("0"))           // no dot
        assertFalse(detector.detect("123."))        // nothing after dot
        assertFalse(detector.detect("1.2.3"))       // too many dots
        assertFalse(detector.detect("1a.2"))        // invalid char
        assertFalse(detector.detect(""))            // empty string
        assertFalse(detector.detect("0..3"))            // empty string
    }
}
