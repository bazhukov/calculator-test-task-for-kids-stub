package com.limudai.calculator

import com.limudai.calculator.engine.DefaultExpressionEvaluator
import com.limudai.calculator.engine.ExpressionEvaluator
import com.limudai.calculator.errors.DivisionByZeroException
import com.limudai.calculator.errors.EmptyExpressionException
import com.limudai.calculator.errors.FractionalResultException
import com.limudai.calculator.errors.InvalidTokenException
import com.limudai.calculator.errors.MismatchedParenthesesException
import org.junit.jupiter.api.Disabled
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

@Disabled("Enable after calculator implementation is complete")
class CalculatorContractTest {
    private val evaluator: ExpressionEvaluator = DefaultExpressionEvaluator()

    @Test
    fun `supports basic arithmetic operations`() {
        assertEquals(7L, evaluator.evaluate("3 + 4"))
        assertEquals(7L, evaluator.evaluate("10 - 3"))
        assertEquals(21L, evaluator.evaluate("7 * 3"))
        assertEquals(4L, evaluator.evaluate("20 / 5"))
    }

    @Test
    fun `supports power operation`() {
        assertEquals(8L, evaluator.evaluate("2 ** 3"))
        assertEquals(81L, evaluator.evaluate("(3 + 0) ** 4"))
    }

    @Test
    fun `supports bitwise operations`() {
        assertEquals(1L, evaluator.evaluate("5 & 3"))
        assertEquals(7L, evaluator.evaluate("5 | 2"))
        assertEquals(6L, evaluator.evaluate("5 xor 3"))
        assertEquals(-6L, evaluator.evaluate("!5"))
    }

    @Test
    fun `supports parentheses precedence`() {
        assertEquals(20L, evaluator.evaluate("(2 + 3) * 4"))
        assertEquals(14L, evaluator.evaluate("2 + 3 * 4"))
    }

    @Test
    fun `supports mixed arithmetic and bitwise operations`() {
        assertEquals(2L, evaluator.evaluate("(5 + 1) & 3"))
        assertEquals(19L, evaluator.evaluate("(2 ** 4) + (7 & 3)"))
    }

    @Test
    fun `throws for division by zero`() {
        assertFailsWith<DivisionByZeroException> {
            evaluator.evaluate("10 / 0")
        }
    }

    @Test
    fun `throws for empty expression`() {
        assertFailsWith<EmptyExpressionException> {
            evaluator.evaluate("   ")
        }
    }

    @Test
    fun `throws for invalid token`() {
        assertFailsWith<InvalidTokenException> {
            evaluator.evaluate("2 + a")
        }
    }

    @Test
    fun `throws for mismatched parentheses`() {
        assertFailsWith<MismatchedParenthesesException> {
            evaluator.evaluate("(2 + 3")
        }
    }

    @Test
    fun `throws when mixed expression contains fractional arithmetic part`() {
        assertFailsWith<FractionalResultException> {
            evaluator.evaluate("((5 / 2) + 1) & 3")
        }

        assertFailsWith<FractionalResultException> {
            evaluator.evaluate("!((9 - 4) / 2)")
        }
    }
}
