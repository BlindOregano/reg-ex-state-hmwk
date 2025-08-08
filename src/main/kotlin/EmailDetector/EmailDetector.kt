package org.example.EmailDetector

import org.example.State

class EmailDetector {
    fun detect(input: String): Boolean {
        if (input.isEmpty()) return false

        val context = EmailContext()
        var state: State = StartState(context)

        for (char in input) {
            state = state.next(char)
        }

        return state.isAccepting()
    }
}
