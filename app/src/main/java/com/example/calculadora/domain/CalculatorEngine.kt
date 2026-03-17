package com.example.calculadora.domain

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
            value.isNaN() || value.isInfinite() -> "0"
            value.toLong().toDouble() == value -> value.toLong().toString()
            else -> {
                // Evitar notación científica y ceros extra (ej: 0.2 no debe ser 0.20000000...)
                val s = "%.15g".format(value).replace(',', '.')
                if ('.' in s) s.trimEnd('0').trimEnd('.').ifEmpty { "0" } else s
            }
        }
    }
}
