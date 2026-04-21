package com.limudai.calculator.errors

sealed class EvaluationException(message: String) : RuntimeException(message)

class EmptyExpressionException : EvaluationException("Expression is empty")

class InvalidTokenException(token: String) : EvaluationException("Invalid token: $token")

class MismatchedParenthesesException : EvaluationException("Mismatched parentheses")

class DivisionByZeroException : EvaluationException("Division by zero")

class FractionalResultException : EvaluationException("Fractional values are not allowed in integer expressions")

class OverflowException : EvaluationException("Numeric overflow")

class UnexpectedTokenException(token: String) : EvaluationException("Unexpected token: $token")
