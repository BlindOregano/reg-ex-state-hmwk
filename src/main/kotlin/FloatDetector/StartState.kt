package org.example.FloatDetector

import org.example.State

class StartState : State {
    override fun next(char: Char): State = when (char) {
        in '1'..'9' -> IntegerPartState(periodSeen = false)
        '0' -> LeadingZeroState()
        '.' -> DotState()
        else -> InvalidState()
    }

    override fun isAccepting(): Boolean = false
}
