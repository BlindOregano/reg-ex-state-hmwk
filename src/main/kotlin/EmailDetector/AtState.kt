package org.example.EmailDetector

import org.example.State

class AtState(private val ctx: EmailContext) : State {
    override fun next(char: Char): State = when {
        char == '.' && ctx.part2Length > 0 && !ctx.dotSeen -> {
            ctx.dotSeen = true
            DotState(ctx)
        }
        char == '.' -> InvalidState()
        char == ' ' || char == '@' -> InvalidState()
        else -> {
            ctx.part2Length++
            this
        }
    }

    override fun isAccepting(): Boolean = false
}
