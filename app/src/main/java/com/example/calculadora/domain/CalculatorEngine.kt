package com.example.calculadora.domain

/**
 * Lógica pura de cálculo. Sin estado, solo operaciones.
 */
object CalculatorEngine {

    fun calculate(a: Double, b: Double, op: String): Double = when (op) {
        "+" -> a + b
        "−" -> a - b
        "×" -> a * b
        "÷" -> if (b != 0.0) a / b else a
        else -> b
    }

    fun formatResult(value: Double): String {
        return when {
            value == value.toLong().toDouble() -> value.toLong().toString()
            value in 1e-6..1e10 || value in -1e10..-1e-6 ->
                "%.8g".format(value).replace(',', '.')
            else -> value.toString()
        }
    }
}
