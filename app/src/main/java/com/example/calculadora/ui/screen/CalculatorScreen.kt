package com.example.calculadora.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.calculadora.data.HistoryRepository
import com.example.calculadora.domain.CalculatorEngine
import com.example.calculadora.ui.components.CalcButton
import com.example.calculadora.ui.components.CalculatorDisplay
import com.example.calculadora.ui.components.HistoryIcon
import com.example.calculadora.ui.components.HistorySheet
import com.example.calculadora.ui.theme.ButtonFunction
import com.example.calculadora.ui.theme.ButtonFunctionPressed
import com.example.calculadora.ui.theme.ButtonFunctionText
import com.example.calculadora.ui.theme.ButtonNumber
import com.example.calculadora.ui.theme.ButtonNumberPressed
import com.example.calculadora.ui.theme.ButtonOperator
import com.example.calculadora.ui.theme.ButtonOperatorPressed
import com.example.calculadora.ui.theme.ButtonOperatorText
import com.example.calculadora.ui.theme.CalculatorBackground
import com.example.calculadora.ui.theme.DisplayText

@Composable
fun CalculatorScreen() {
    var displayValue by remember { mutableStateOf("0") }
    var previousValue by remember { mutableStateOf<Double?>(null) }
    var pendingOperation by remember { mutableStateOf<String?>(null) }
    var shouldResetDisplay by remember { mutableStateOf(false) }
    var expressionLine by remember { mutableStateOf("") }
    var history by remember { mutableStateOf<List<HistoryRepository.HistoryEntry>>(emptyList()) }
    var showHistorySheet by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val repo = remember { HistoryRepository(context.applicationContext) }
    LaunchedEffect(Unit) { history = repo.getHistory() }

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
            expressionLine =
                "${formatForDisplay(previousValue!!)} ${pendingOperation!!} $displayValue"
        }
    }

    fun onOperator(op: String) {
        val current = displayValue.toDoubleOrNull() ?: return
        if (pendingOperation != null && previousValue != null && !shouldResetDisplay) {
            val result = CalculatorEngine.calculate(previousValue!!, current, pendingOperation!!)
            displayValue = CalculatorEngine.formatResult(result)
            previousValue = result
            expressionLine = "${CalculatorEngine.formatResult(previousValue!!)} $op "
        } else {
            previousValue = current
            // Usar displayValue (ej: "0.2") para no convertir Double→String y evitar 0.20000000...
            expressionLine = "$displayValue $op "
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
            expressionLine = "${formatForDisplay(prev)} $op $displayValue ="
            displayValue = CalculatorEngine.formatResult(result)
            repo.addEntry(expressionLine, displayValue)
            history = repo.getHistory()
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
            expressionLine =
                "${formatForDisplay(previousValue!!)} ${pendingOperation!!} $displayValue"
        }
    }

    val showResult = expressionLine.endsWith("=")
    val secondaryLine = if (showResult) expressionLine else ""
    val mainLine = if (showResult) displayValue else (expressionLine.ifEmpty { displayValue })

    if (showHistorySheet) {
        HistorySheet(
            history = history,
            onDismiss = { showHistorySheet = false },
            onEntryClick = { entry ->
                displayValue = entry.result
                expressionLine = ""
                shouldResetDisplay = true
                showHistorySheet = false
            },
            onClearHistory = {
                repo.clearHistory()
                history = emptyList()
                showHistorySheet = false
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CalculatorBackground)
            .padding(12.dp),
        horizontalAlignment = Alignment.End
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .padding(8.dp)
                    .size(44.dp)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) { showHistorySheet = true },
                contentAlignment = Alignment.Center
            ) {
                HistoryIcon(size = 26.dp, color = DisplayText)
            }
        }
        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.Bottom
        ) {
            CalculatorDisplay(
                secondaryLine = secondaryLine,
                mainLine = mainLine
            )
        }

        val spacing = 12.dp
        val buttonSpacing = 12.dp

        // Fila 1: Borrar, AC, %, ÷
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(buttonSpacing)
        ) {
            CalcButton(
                text = "⌫",
                color = ButtonFunction,
                textColor = ButtonFunctionText,
                colorPressed = ButtonFunctionPressed,
                modifier = Modifier.weight(1f)
            ) { onBackspace() }
            CalcButton(
                text = "AC",
                color = ButtonFunction,
                textColor = ButtonFunctionText,
                colorPressed = ButtonFunctionPressed,
                modifier = Modifier.weight(1f)
            ) { onClear() }
            CalcButton(
                text = "%",
                color = ButtonFunction,
                textColor = ButtonFunctionText,
                colorPressed = ButtonFunctionPressed,
                modifier = Modifier.weight(1f)
            ) { onPercent() }
            CalcButton(
                text = "÷",
                color = ButtonOperator,
                textColor = ButtonOperatorText,
                colorPressed = ButtonOperatorPressed,
                modifier = Modifier.weight(1f),
                onClick = { onOperator("÷") }
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = spacing),
            horizontalArrangement = Arrangement.spacedBy(buttonSpacing)
        ) {
            CalcButton(
                text = "7",
                color = ButtonNumber,
                colorPressed = ButtonNumberPressed,
                modifier = Modifier.weight(1f)
            ) { onDigit("7") }
            CalcButton(
                text = "8",
                color = ButtonNumber,
                colorPressed = ButtonNumberPressed,
                modifier = Modifier.weight(1f)
            ) { onDigit("8") }
            CalcButton(
                text = "9",
                color = ButtonNumber,
                colorPressed = ButtonNumberPressed,
                modifier = Modifier.weight(1f)
            ) { onDigit("9") }
            CalcButton(
                text = "×",
                color = ButtonOperator,
                textColor = ButtonOperatorText,
                colorPressed = ButtonOperatorPressed,
                modifier = Modifier.weight(1f),
                onClick = { onOperator("×") }
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = spacing),
            horizontalArrangement = Arrangement.spacedBy(buttonSpacing)
        ) {
            CalcButton(
                text = "4",
                color = ButtonNumber,
                colorPressed = ButtonNumberPressed,
                modifier = Modifier.weight(1f)
            ) { onDigit("4") }
            CalcButton(
                text = "5",
                color = ButtonNumber,
                colorPressed = ButtonNumberPressed,
                modifier = Modifier.weight(1f)
            ) { onDigit("5") }
            CalcButton(
                text = "6",
                color = ButtonNumber,
                colorPressed = ButtonNumberPressed,
                modifier = Modifier.weight(1f)
            ) { onDigit("6") }
            CalcButton(
                text = "−",
                color = ButtonOperator,
                textColor = ButtonOperatorText,
                colorPressed = ButtonOperatorPressed,
                modifier = Modifier.weight(1f),
                onClick = { onOperator("−") }
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = spacing),
            horizontalArrangement = Arrangement.spacedBy(buttonSpacing)
        ) {
            CalcButton(
                text = "1",
                color = ButtonNumber,
                colorPressed = ButtonNumberPressed,
                modifier = Modifier.weight(1f)
            ) { onDigit("1") }
            CalcButton(
                text = "2",
                color = ButtonNumber,
                colorPressed = ButtonNumberPressed,
                modifier = Modifier.weight(1f)
            ) { onDigit("2") }
            CalcButton(
                text = "3",
                color = ButtonNumber,
                colorPressed = ButtonNumberPressed,
                modifier = Modifier.weight(1f)
            ) { onDigit("3") }
            CalcButton(
                text = "+",
                color = ButtonOperator,
                textColor = ButtonOperatorText,
                colorPressed = ButtonOperatorPressed,
                modifier = Modifier.weight(1f),
                onClick = { onOperator("+") }
            )
        }

        // Fila 5: ±, 0, coma, =
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = spacing),
            horizontalArrangement = Arrangement.spacedBy(buttonSpacing)
        ) {
            CalcButton(
                text = "±",
                color = ButtonFunction,
                textColor = ButtonFunctionText,
                colorPressed = ButtonFunctionPressed,
                modifier = Modifier.weight(1f)
            ) { onToggleSign() }
            CalcButton(
                text = "0",
                color = ButtonNumber,
                colorPressed = ButtonNumberPressed,
                modifier = Modifier.weight(1f)
            ) { onDigit("0") }
            CalcButton(
                text = ",",
                color = ButtonNumber,
                colorPressed = ButtonNumberPressed,
                modifier = Modifier.weight(1f)
            ) { onDigit(".") }
            CalcButton(
                text = "=",
                color = ButtonOperator,
                textColor = ButtonOperatorText,
                colorPressed = ButtonOperatorPressed,
                modifier = Modifier.weight(1f),
                onClick = { onEquals() }
            )
        }
    }
}

private fun formatForDisplay(value: Double): String = CalculatorEngine.formatResult(value)
