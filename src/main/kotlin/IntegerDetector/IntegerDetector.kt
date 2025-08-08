package org.example.IntegerDetector

import org.example.IntegerDetector.StartState
import org.example.State
import kotlin.text.iterator

class IntegerDetector {
    fun detect(input: String): Boolean {
        var state: State = StartState()

        for (char in input) {
            state = state.next(char)
        }

        return state.isAccepting()
    }
}