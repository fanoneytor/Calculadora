package com.example.calculadora

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.calculadora.ui.screen.CalculatorScreen
import com.example.calculadora.ui.theme.CalculadoraTheme
import com.example.calculadora.ui.theme.CalculatorBackground

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculadoraTheme {
                CalculatorScreen()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CalculatorPreview() {
    CalculadoraTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(CalculatorBackground)
        ) {
            CalculatorScreen()
        }
    }
}
