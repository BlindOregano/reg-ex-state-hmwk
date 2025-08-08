package org.example.BinaryDetector

import org.example.State

class StartState : State {
    override fun next(char: Char): State = when (char) {
        '1' -> MiddleState()
        else -> InvalidState()
    }

    override fun isAccepting(): Boolean = false
}
