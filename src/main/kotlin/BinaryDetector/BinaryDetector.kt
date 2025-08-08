package org.example.BinaryDetector

import org.example.State

class BinaryDetector {
    fun detect(input: String): Boolean {
        if (input.isEmpty()) return false

        var state: State = StartState()
        var lastChar: Char? = null

        for (char in input) {
            state = state.next(char)
            lastChar = char
        }

        return state.isAccepting() && lastChar == '1'
    }
}
