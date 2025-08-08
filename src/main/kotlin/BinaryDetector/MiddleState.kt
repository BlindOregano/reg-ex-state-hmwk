package org.example.BinaryDetector

import org.example.State

class MiddleState : State {
    override fun next(char: Char): State = when (char) {
        '0', '1' -> this
        else -> InvalidState()
    }

    override fun isAccepting(): Boolean = true // Temporarily accepting; final decision depends on last char being '1'
}
