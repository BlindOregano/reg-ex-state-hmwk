package org.example.FloatDetector

import org.example.State

class FloatDetector {
    fun detect(input: String): Boolean {
        if (input.isEmpty()) return false

        var state: State = StartState()
        for (char in input) {
            state = state.next(char)
        }

        return state.isAccepting()
    }
}
