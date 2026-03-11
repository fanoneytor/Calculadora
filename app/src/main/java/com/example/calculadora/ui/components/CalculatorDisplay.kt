package com.example.calculadora.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculadora.ui.theme.DisplayText
import com.example.calculadora.ui.theme.ExpressionText

/**
 * Pantalla de la calculadora.
 * - Línea secundaria (arriba, pequeña): la operación completada (ej. "9×9 =").
 * - Línea principal (abajo, grande): mientras se calcula muestra la cuenta; al pulsar = muestra el resultado.
 */
@Composable
fun CalculatorDisplay(
    secondaryLine: String,
    mainLine: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 24.dp),
        horizontalAlignment = androidx.compose.ui.Alignment.End
    ) {
        if (secondaryLine.isNotEmpty()) {
            Text(
                text = secondaryLine,
                color = ExpressionText,
                fontSize = 28.sp,
                fontWeight = FontWeight.Normal,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.End
            )
        }
        Text(
            text = mainLine,
            color = DisplayText,
            fontSize = 72.sp,
            fontWeight = FontWeight.Light,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.End
        )
    }
}
