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

// DataStore para guardar última configuración
val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "mimicavp_prefs")

class CategoryRepository(private val context: Context) {

    companion object {
        val KEY_ROUND_TIME = intPreferencesKey("round_time")
        val KEY_CATEGORIES = stringSetPreferencesKey("categories")
        val KEY_PLAYER_COUNT = intPreferencesKey("player_count")
    }

    val savedConfig: Flow<Triple<Int, Set<String>, Int>> = context.dataStore.data.map { prefs ->
        Triple(
            prefs[KEY_ROUND_TIME] ?: 60,
            prefs[KEY_CATEGORIES] ?: setOf("Venezuela", "Perú"),
            prefs[KEY_PLAYER_COUNT] ?: 2
        )
    }

    suspend fun saveConfig(roundTime: Int, categories: Set<String>, playerCount: Int) {
        context.dataStore.edit { prefs ->
            prefs[KEY_ROUND_TIME] = roundTime
            prefs[KEY_CATEGORIES] = categories
            prefs[KEY_PLAYER_COUNT] = playerCount
        }
    }
}
