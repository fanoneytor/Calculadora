package com.example.calculadora.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.calculadora.domain.CalculatorEngine
import com.example.calculadora.ui.components.CalcButton
import com.example.calculadora.ui.components.CalculatorDisplay
import com.example.calculadora.ui.theme.ButtonNumber
import com.example.calculadora.ui.theme.ButtonOperator
import com.example.calculadora.ui.theme.ButtonOperatorText
import com.example.calculadora.ui.theme.CalculatorBackground

@Composable
fun CalculatorScreen() {
    var displayValue by remember { mutableStateOf("0") }
    var previousValue by remember { mutableStateOf<Double?>(null) }
    var pendingOperation by remember { mutableStateOf<String?>(null) }
    var shouldResetDisplay by remember { mutableStateOf(false) }
    var expressionLine by remember { mutableStateOf("") }

    fun onDigit(digit: String) {
        displayValue = when {
            shouldResetDisplay -> digit
            displayValue == "0" && digit != "." -> digit
            digit == "." -> if (displayValue.contains(".")) displayValue else displayValue + digit
            else -> displayValue + digit
        }
        shouldResetDisplay = false
        // Actualizar línea de expresión: "prev op current"
        if (pendingOperation != null && previousValue != null) {
            expressionLine = "${formatForDisplay(previousValue!!)} ${pendingOperation!!} $displayValue"
        }
    }

    fun onOperator(op: String) {
        val current = displayValue.toDoubleOrNull() ?: return
        if (pendingOperation != null && previousValue != null && !shouldResetDisplay) {
            val result = CalculatorEngine.calculate(previousValue!!, current, pendingOperation!!)
            displayValue = CalculatorEngine.formatResult(result)
            previousValue = result
            expressionLine = "${formatForDisplay(previousValue!!)} $op "
        } else {
            previousValue = current
            expressionLine = "${formatForDisplay(current)} $op "
        }
        pendingOperation = op
        shouldResetDisplay = true
    }

    fun onEquals() {
        val current = displayValue.toDoubleOrNull() ?: return
        val prev = previousValue ?: current
        val op = pendingOperation
        if (op != null) {
            val result = CalculatorEngine.calculate(prev, current, op)
            expressionLine = "${formatForDisplay(prev)} $op ${formatForDisplay(current)} ="
            displayValue = CalculatorEngine.formatResult(result)
            previousValue = null
            pendingOperation = null
        }
        shouldResetDisplay = true
    }

    fun onClear() {
        displayValue = "0"
        previousValue = null
        pendingOperation = null
        shouldResetDisplay = false
        expressionLine = ""
    }

    fun onToggleSign() {
        val v = displayValue.toDoubleOrNull() ?: return
        displayValue = CalculatorEngine.formatResult(-v)
    }

    fun onPercent() {
        val v = displayValue.toDoubleOrNull() ?: return
        displayValue = CalculatorEngine.formatResult(v / 100.0)
    }

    fun onBackspace() {
        if (expressionLine.endsWith("=")) {
            expressionLine = ""
            return
        }
        displayValue = when {
            displayValue.length <= 1 -> "0"
            else -> displayValue.dropLast(1)
        }
        if (pendingOperation != null && previousValue != null) {
            expressionLine = "${formatForDisplay(previousValue!!)} ${pendingOperation!!} $displayValue"
        }
    }

    val showResult = expressionLine.endsWith("=")
    val secondaryLine = if (showResult) expressionLine else ""
    val mainLine = if (showResult) displayValue else (expressionLine.ifEmpty { displayValue })

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CalculatorBackground)
            .padding(12.dp),
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.Bottom
    ) {
        CalculatorDisplay(
            secondaryLine = secondaryLine,
            mainLine = mainLine
        )

        val spacing = 12.dp
        val buttonSpacing = 12.dp

        // Fila 1: Borrar, AC, %, ÷
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(buttonSpacing)
        ) {
            CalcButton(text = "⌫", color = ButtonNumber, modifier = Modifier.weight(1f)) { onBackspace() }
            CalcButton(text = "AC", color = ButtonNumber, modifier = Modifier.weight(1f)) { onClear() }
            CalcButton(text = "%", color = ButtonNumber, modifier = Modifier.weight(1f)) { onPercent() }
            CalcButton(
                text = "÷",
                color = ButtonOperator,
                textColor = ButtonOperatorText,
                modifier = Modifier.weight(1f),
                onClick = { onOperator("÷") }
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(top = spacing),
            horizontalArrangement = Arrangement.spacedBy(buttonSpacing)
        ) {
            CalcButton(text = "7", color = ButtonNumber, modifier = Modifier.weight(1f)) { onDigit("7") }
            CalcButton(text = "8", color = ButtonNumber, modifier = Modifier.weight(1f)) { onDigit("8") }
            CalcButton(text = "9", color = ButtonNumber, modifier = Modifier.weight(1f)) { onDigit("9") }
            CalcButton(
                text = "×",
                color = ButtonOperator,
                textColor = ButtonOperatorText,
                modifier = Modifier.weight(1f),
                onClick = { onOperator("×") }
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(top = spacing),
            horizontalArrangement = Arrangement.spacedBy(buttonSpacing)
        ) {
            CalcButton(text = "4", color = ButtonNumber, modifier = Modifier.weight(1f)) { onDigit("4") }
            CalcButton(text = "5", color = ButtonNumber, modifier = Modifier.weight(1f)) { onDigit("5") }
            CalcButton(text = "6", color = ButtonNumber, modifier = Modifier.weight(1f)) { onDigit("6") }
            CalcButton(
                text = "−",
                color = ButtonOperator,
                textColor = ButtonOperatorText,
                modifier = Modifier.weight(1f),
                onClick = { onOperator("−") }
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(top = spacing),
            horizontalArrangement = Arrangement.spacedBy(buttonSpacing)
        ) {
            CalcButton(text = "1", color = ButtonNumber, modifier = Modifier.weight(1f)) { onDigit("1") }
            CalcButton(text = "2", color = ButtonNumber, modifier = Modifier.weight(1f)) { onDigit("2") }
            CalcButton(text = "3", color = ButtonNumber, modifier = Modifier.weight(1f)) { onDigit("3") }
            CalcButton(
                text = "+",
                color = ButtonOperator,
                textColor = ButtonOperatorText,
                modifier = Modifier.weight(1f),
                onClick = { onOperator("+") }
            )
        }

        // Fila 5: ±, 0, coma, =
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = spacing),
            horizontalArrangement = Arrangement.spacedBy(buttonSpacing)
        ) {
            CalcButton(text = "±", color = ButtonNumber, modifier = Modifier.weight(1f)) { onToggleSign() }
            CalcButton(text = "0", color = ButtonNumber, modifier = Modifier.weight(1f)) { onDigit("0") }
            CalcButton(text = ",", color = ButtonNumber, modifier = Modifier.weight(1f)) { onDigit(".") }
            CalcButton(
                text = "=",
                color = ButtonOperator,
                textColor = ButtonOperatorText,
                modifier = Modifier.weight(1f),
                onClick = { onEquals() }
            )
        }
    }
}

private fun formatForDisplay(value: Double): String = CalculatorEngine.formatResult(value)
