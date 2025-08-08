package org.example.EmailDetector

import org.example.State

class StartState(private val ctx: EmailContext) : State {
    override fun next(char: Char): State = when {
        char == '@' && ctx.part1Length > 0 -> {
            ctx.atSeen = true
            AtState(ctx)
        }
        char == ' ' || char == '@' -> InvalidState()
        else -> {
            ctx.part1Length++
            this
        }
    }

    override fun isAccepting(): Boolean = false
}