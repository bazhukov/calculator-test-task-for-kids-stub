package com.limudai.calculator.lexer

sealed interface Token {
    data class Number(val value: Long) : Token

    data object Plus : Token
    data object Minus : Token
    data object Multiply : Token
    data object Divide : Token
    data object Power : Token

    data object BitwiseXor : Token
    data object BitwiseOr : Token
    data object BitwiseAnd : Token
    data object BitwiseNot : Token

    data object LeftParen : Token
    data object RightParen : Token

    data object EndOfInput : Token
}
