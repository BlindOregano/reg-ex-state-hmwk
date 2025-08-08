package org.example.FloatDetector

import org.example.State

class IntegerPartState(private val periodSeen: Boolean) : State {
    override fun next(char: Char): State = when {
        char in '0'..'9' -> this
        char == '.' && !periodSeen -> DotState()
        else -> InvalidState()
    }

    override fun isAccepting(): Boolean = false
}
