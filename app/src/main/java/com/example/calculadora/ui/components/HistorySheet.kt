package com.example.calculadora.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculadora.data.HistoryRepository
import com.example.calculadora.ui.theme.ExpressionText
import com.example.calculadora.ui.theme.HistorySheetBackground
import com.example.calculadora.ui.theme.HistorySheetCloseButton
import com.example.calculadora.ui.theme.HistorySheetDivider
import com.example.calculadora.ui.theme.HistorySheetHandle
import com.example.calculadora.ui.theme.DisplayText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistorySheet(
    history: List<HistoryRepository.HistoryEntry>,
    onDismiss: () -> Unit,
    onEntryClick: (HistoryRepository.HistoryEntry) -> Unit,
    onClearHistory: () -> Unit,
    modifier: Modifier = Modifier
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        modifier = modifier,
        containerColor = HistorySheetBackground,
        scrimColor = Color.Black.copy(alpha = 0.5f),
        dragHandle = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp, bottom = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .width(36.dp)
                        .padding(vertical = 5.dp)
                        .background(
                            color = HistorySheetHandle,
                            shape = RoundedCornerShape(2.dp)
                        )
                )
            }
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 32.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Editar",
                    color = DisplayText,
                    fontSize = 17.sp
                )
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(HistorySheetCloseButton)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) { onDismiss() },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "✕",
                        color = DisplayText,
                        fontSize = 14.sp
                    )
                }
            }

            if (history.isEmpty()) {
                Text(
                    text = "Aún no hay operaciones guardadas",
                    color = ExpressionText,
                    fontSize = 16.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    fontWeight = FontWeight.Normal
                )
            } else {
                Text(
                    text = "Hoy",
                    color = DisplayText,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
                )
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(0.dp),
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    items(history.size) { index ->
                        if (index > 0) {
                            HorizontalDivider(
                                color = HistorySheetDivider,
                                thickness = 1.dp,
                                modifier = Modifier.padding(horizontal = 20.dp)
                            )
                        }
                        HistoryItem(
                            expression = history[index].expression,
                            result = history[index].result,
                            onClick = { onEntryClick(history[index]) }
                        )
                    }
                }
                HorizontalDivider(
                    color = HistorySheetDivider,
                    thickness = 1.dp,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
                )
                Text(
                    text = "Borrar historial",
                    color = ExpressionText,
                    fontSize = 16.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) { onClearHistory() }
                        .padding(20.dp)
                )
            }
        }
    }
}

@Composable
private fun HistoryItem(
    expression: String,
    result: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            )
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        Text(
            text = expression.replace(" =", ""),
            color = ExpressionText,
            fontSize = 17.sp,
            maxLines = 1
        )
        Text(
            text = result,
            color = DisplayText,
            fontSize = 28.sp,
            fontWeight = FontWeight.Normal,
            maxLines = 1
        )
    }
}
