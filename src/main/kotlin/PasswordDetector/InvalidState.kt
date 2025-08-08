package org.example.PasswordDetector

import org.example.State

class InvalidState : State {
    override fun next(char: Char): State = this
    override fun isAccepting(): Boolean = false
}
