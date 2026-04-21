package com.limudai.calculator

import com.limudai.calculator.engine.DefaultExpressionEvaluator
import com.limudai.calculator.engine.ExpressionEvaluator
import com.limudai.calculator.errors.EvaluationException

fun main() {
    val evaluator: ExpressionEvaluator = DefaultExpressionEvaluator()

    println("Console calculator. Type expression or 'exit' to quit.")
    while (true) {
        print("> ")
        val input = readlnOrNull()?.trim() ?: break

        if (input.equals("exit", ignoreCase = true)) {
            println("Bye.")
            break
        }
        if (input.isBlank()) {
            println("Error: expression is empty")
            continue
        }

        try {
            val result = evaluator.evaluate(input)
            println(result)
        } catch (ex: EvaluationException) {
            println("Error: ${ex.message}")
        } catch (ex: UnsupportedOperationException) {
            println("Error: calculator engine is not implemented yet")
        }
    }
}
