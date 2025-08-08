package org.example.PasswordDetector

import org.example.State

class ValidatingState(private val ctx: PasswordContext) : State {
    override fun next(char: Char): State = when (char) {
        ' ' -> InvalidState()
        else -> {
            ctx.update(char)
            this
        }
    }

    override fun isAccepting(): Boolean =
        ctx.length >= 8 && ctx.hasUpper && ctx.hasSpecial && !ctx.endsWithSpecial
}
