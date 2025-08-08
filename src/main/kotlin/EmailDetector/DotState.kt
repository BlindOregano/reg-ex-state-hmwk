package org.example.EmailDetector

import org.example.State

class DotState(private val ctx: EmailContext) : State {
    override fun next(char: Char): State = when {
        char == ' ' || char == '@' || char == '.' -> InvalidState()
        else -> {
            ctx.part3Length++
            this
        }
    }

    override fun isAccepting(): Boolean =
        ctx.atSeen && ctx.dotSeen && ctx.part1Length > 0 && ctx.part2Length > 0 && ctx.part3Length > 0
}
