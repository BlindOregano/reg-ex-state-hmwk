package org.example.BinaryDetector

import org.example.State

class InvalidState : State {
    override fun next(char: Char): State = this
    override fun isAccepting(): Boolean = false
}
