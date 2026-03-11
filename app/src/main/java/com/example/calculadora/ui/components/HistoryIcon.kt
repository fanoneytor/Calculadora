package com.example.calculadora.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.History
import androidx.compose.material3.Icon
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Icono de historial (reloj con flecha), mismo símbolo que la calculadora del iPhone.
 */
@Composable
fun HistoryIcon(
    modifier: Modifier = Modifier,
    size: Dp = 24.dp,
    color: Color = Color.White
) {
    Icon(
        imageVector = Icons.Outlined.History,
        contentDescription = "Historial",
        modifier = modifier.size(size),
        tint = color
    )
}
