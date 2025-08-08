import org.example.PasswordDetector.PasswordDetector
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class PasswordDetectorTest {
    private val detector = PasswordDetector()

    @Test
    fun testValidPasswords() {
        assertTrue(detector.detect("aaaaH!aa"))
        assertTrue(detector.detect("1234567*9J"))
        assertTrue(detector.detect("asdpoiH@123"))
        assertTrue(detector.detect("Abcdef@1"))
    }

    @Test
    fun testInvalidPasswords() {
        assertFalse(detector.detect("a"))               // too short
        assertFalse(detector.detect("aaaaaaa!"))        // no uppercase, ends with special
        assertFalse(detector.detect("aaaHaaaaa"))       // no special
        assertFalse(detector.detect("Abbbbbbb!"))       // ends with special
        assertFalse(detector.detect("        "))        // spaces only
        assertFalse(detector.detect("abcDefGh"))        // no special
        assertFalse(detector.detect("T  kdkdkd lsls lsls!! ")) // spaces
    }
}
