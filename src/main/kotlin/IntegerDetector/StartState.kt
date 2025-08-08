package org.example.IntegerDetector

import org.example.State

class StartState : State {
    override fun next(char: Char): State {
        return when (char) {
            in '1'..'9' -> DigitState()
            else -> InvalidState()
        }
    }

    override fun isAccepting(): Boolean = false
}