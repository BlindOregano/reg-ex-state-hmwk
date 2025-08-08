package org.example.FloatDetector

import org.example.State

class FractionalPartState : State {
    override fun next(char: Char): State = if (char in '0'..'9') this else InvalidState()
    override fun isAccepting(): Boolean = true
}
