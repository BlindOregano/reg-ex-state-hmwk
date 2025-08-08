package org.example.PasswordDetector

import org.example.State

class StartState(private val ctx: PasswordContext) : State {
    override fun next(char: Char): State = when (char) {
        ' ' -> InvalidState()
        else -> {
            ctx.update(char)
            ValidatingState(ctx)
        }
    }

    override fun isAccepting(): Boolean = false
}
