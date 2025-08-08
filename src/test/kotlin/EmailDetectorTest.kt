import org.example.EmailDetector.EmailDetector
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class EmailDetectorTest {
    private val detector = EmailDetector()

    @Test
    fun testValidEmails() {
        assertTrue(detector.detect("a@b.c"))
        assertTrue(detector.detect("name@domain.com"))
        assertTrue(detector.detect("123@456.789"))
        assertTrue(detector.detect("x@y.z"))
        assertTrue(detector.detect(".abc@d.ww"))          // leading period. Acceptable for email

    }

    @Test
    fun testInvalidEmails() {
        assertFalse(detector.detect("@b.c"))          // part1 empty
        assertFalse(detector.detect("a@b@c.com"))     // too many @
        assertFalse(detector.detect("a@b.c.d"))       // too many dots after @
        assertFalse(detector.detect("a@.c"))          // empty part2
        assertFalse(detector.detect("a@b."))          // empty part3
        assertFalse(detector.detect("a b@c.d"))       // space
        assertFalse(detector.detect("abc@"))          // missing part2/3
        assertFalse(detector.detect(". abc@"))          // missing part2/3, start with .

    }
}
