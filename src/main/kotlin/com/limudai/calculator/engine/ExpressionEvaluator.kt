package com.limudai.calculator.engine

interface ExpressionEvaluator {
    fun evaluate(expression: String): Long
}
