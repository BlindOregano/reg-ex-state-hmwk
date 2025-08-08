package org.example.PasswordDetector

import org.example.State

class PasswordDetector {
    fun detect(input: String): Boolean {
        if (input.isEmpty()) return false

        val ctx = PasswordContext()
        var state: State = StartState(ctx)

        for (char in input) {
            state = state.next(char)
        }

        return state.isAccepting()
    }
}
