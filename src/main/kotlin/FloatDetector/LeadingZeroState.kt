package org.example.FloatDetector

import org.example.State

class LeadingZeroState : State {
    override fun next(char: Char): State = if (char == '.') DotState() else InvalidState()
    override fun isAccepting(): Boolean = false
}
