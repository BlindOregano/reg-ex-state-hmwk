package org.example.PasswordDetector

import org.example.State

class PasswordContext {
    var length = 0
    var hasUpper = false
    var hasSpecial = false
    var endsWithSpecial = false

    fun update(char: Char) {
        length++
        if (char.isUpperCase()) hasUpper = true
        if (char in "!@#$%&*") {
            hasSpecial = true
            endsWithSpecial = true
        } else {
            endsWithSpecial = false
        }
    }
}
