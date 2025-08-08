package org.example.FloatDetector

import org.example.State

class DotState : State {
    override fun next(char: Char): State = if (char in '0'..'9') FractionalPartState() else InvalidState()
    override fun isAccepting(): Boolean = false
}
