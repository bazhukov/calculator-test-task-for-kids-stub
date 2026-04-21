package com.limudai.calculator.engine

import com.limudai.calculator.lexer.Lexer
import com.limudai.calculator.parser.Parser

class DefaultExpressionEvaluator(
    private val lexer: Lexer = Lexer(),
    private val parser: Parser = Parser(),
) : ExpressionEvaluator {
    override fun evaluate(expression: String): Long {
        // Workflow placeholder: tokenize -> parse -> evaluate AST.
        val tokens = lexer.tokenize(expression)
        val ast = parser.parse(tokens)

        throw UnsupportedOperationException("Expression evaluation is not implemented yet. AST: $ast")
    }
}
