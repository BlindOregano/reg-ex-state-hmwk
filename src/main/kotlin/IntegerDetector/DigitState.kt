package org.example.IntegerDetector

import org.example.IntegerDetector.InvalidState
import org.example.State

class DigitState : State {
    override fun next(char: Char): State {
        return if (char in '0'..'9') this else InvalidState()
    }

    override fun isAccepting(): Boolean = true
}