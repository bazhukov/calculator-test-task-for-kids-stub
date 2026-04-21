package com.limudai.calculator.parser

sealed interface AstNode {
    data class NumberNode(val value: Long) : AstNode

    data class UnaryNode(
        val operator: UnaryOperator,
        val operand: AstNode,
    ) : AstNode

    data class BinaryNode(
        val operator: BinaryOperator,
        val left: AstNode,
        val right: AstNode,
    ) : AstNode
}

enum class UnaryOperator {
    PLUS,
    MINUS,
    BITWISE_NOT,
}

enum class BinaryOperator {
    ADD,
    SUBTRACT,
    MULTIPLY,
    DIVIDE,
    POWER,
    BITWISE_XOR,
    BITWISE_OR,
    BITWISE_AND,
}
