import org.example.BinaryDetector.BinaryDetector
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class BinaryDetectorTest {
    private val detector = BinaryDetector()

    @Test
    fun testValidBinaries() {
        assertTrue(detector.detect("1"))
        assertTrue(detector.detect("11"))
        assertTrue(detector.detect("101"))
        assertTrue(detector.detect("100001"))
    }

    @Test
    fun testInvalidBinaries() {
        assertFalse(detector.detect("0"))
        assertFalse(detector.detect("01"))
        assertFalse(detector.detect("10"))
        assertFalse(detector.detect("100010"))
        assertFalse(detector.detect("1a01"))
        assertFalse(detector.detect(""))
    }
}
