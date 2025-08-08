package org.example

interface State {
    fun next(char: Char): State
    fun isAccepting(): Boolean
}