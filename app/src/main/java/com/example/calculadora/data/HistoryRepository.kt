package com.example.calculadora.data

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit

/**
 * Guarda y carga el historial de operaciones (persistido entre sesiones, como en la calculadora del iPhone).
 */
class HistoryRepository(context: Context) {

    private val prefs: SharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getHistory(): List<HistoryEntry> {
        val raw = prefs.getString(KEY_HISTORY, "") ?: ""
        if (raw.isEmpty()) return emptyList()
        return raw.split(SEPARATOR)
            .mapNotNull { line ->
                val parts = line.split(ENTRY_SEP)
                if (parts.size == 2) HistoryEntry(expression = parts[0], result = parts[1])
                else null
            }
            .take(MAX_ENTRIES)
    }

    fun addEntry(expression: String, result: String) {
        val current = getHistory().toMutableList()
        current.add(0, HistoryEntry(expression, result))
        val trimmed = current.take(MAX_ENTRIES)
        prefs.edit {
            putString(KEY_HISTORY, trimmed.joinToString(SEPARATOR) { "${it.expression}$ENTRY_SEP${it.result}" })
        }
    }

    fun clearHistory() {
        prefs.edit { remove(KEY_HISTORY) }
    }

    data class HistoryEntry(val expression: String, val result: String)

    companion object {
        private const val PREFS_NAME = "calculator_prefs"
        private const val KEY_HISTORY = "history"
        private const val SEPARATOR = "\n"
        private const val ENTRY_SEP = "|"
        private const val MAX_ENTRIES = 50
    }
}
