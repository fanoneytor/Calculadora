package com.example.calculadora.ui.theme

import androidx.compose.ui.graphics.Color

// Colores estilo calculadora iPhone
val CalculatorBackground = Color(0xFF000000)
val DisplayText = Color(0xFFFFFFFF)
/** Texto de la línea de expresión/historial (gris suave, estilo iPhone) */
val ExpressionText = Color(0xFFB3B3B3)
val ButtonNumber = Color(0xFF333333)
val ButtonNumberPressed = Color(0xFF505050)
val ButtonFunction = Color(0xFFA5A5A5)      // AC, +/-, %
val ButtonFunctionPressed = Color(0xFFD0D0D0)
val ButtonFunctionText = Color(0xFF000000)
val ButtonOperator = Color(0xFFFE9500)      // ÷, ×, -, +, =
val ButtonOperatorPressed = Color(0xFFFFB84D)
val ButtonOperatorText = Color(0xFFFFFFFF)

// Panel de historial (estilo iPhone, con transparencia)
val HistorySheetBackground = Color(0xE61C1C1E)  // ~90% opacidad
val HistorySheetHandle = Color(0xFF5A5A5C)
val HistorySheetDivider = Color(0x802C2C2E)     // semi-transparente
val HistorySheetCloseButton = Color(0xCC3A3A3C) // ~80% opacidad

// Tema original (por si se usan en otros sitios)
val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)
val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)
