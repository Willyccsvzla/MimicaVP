package com.example.mimicavp.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "mimicavp_prefs")

class CategoryRepository(private val context: Context) {
    companion object {
        val KEY_ROUND_TIME = intPreferencesKey("round_time")
        val KEY_CATEGORIES = stringSetPreferencesKey("categories")
        val KEY_PLAYER_COUNT = intPreferencesKey("player_count")
    }
    val savedConfig: Flow<Triple<Int, Set<String>, Int>> = context.dataStore.data.map { prefs ->
        val available = WordsData.categories.map { it.name }.toSet()
        val stored = prefs[KEY_CATEGORIES].orEmpty().intersect(available)
        Triple((prefs[KEY_ROUND_TIME] ?: 60).coerceIn(60, 120),
            stored.ifEmpty { setOf("Venezuela", "Películas", "Música") },
            (prefs[KEY_PLAYER_COUNT] ?: 2).coerceIn(2, 6))
    }
    suspend fun saveConfig(roundTime: Int, categories: Set<String>, playerCount: Int) {
        val valid = categories.intersect(WordsData.categories.map { it.name }.toSet())
        context.dataStore.edit { prefs ->
            prefs[KEY_ROUND_TIME] = roundTime.coerceIn(60, 120)
            prefs[KEY_CATEGORIES] = valid
            prefs[KEY_PLAYER_COUNT] = playerCount.coerceIn(2, 6)
        }
    }
}