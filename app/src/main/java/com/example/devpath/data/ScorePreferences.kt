package com.example.devpath.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// One DataStore file for the whole app, created the first time it's used.
private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "devpath_prefs")

/**
 * Saves small bits of progress on the device using DataStore Preferences:
 * the best quiz score and which roles the user has opened.
 * Data survives closing the app and restarting the phone.
 */
class ScorePreferences(context: Context) {

    private val dataStore = context.applicationContext.dataStore

    private val bestScoreKey = intPreferencesKey("best_score")
    private val exploredRolesKey = stringSetPreferencesKey("explored_roles")

    /** A Flow emits a new value every time the saved data changes. */
    val bestScore: Flow<Int> = dataStore.data.map { prefs -> prefs[bestScoreKey] ?: 0 }

    val exploredRoleIds: Flow<Set<String>> = dataStore.data.map { prefs -> prefs[exploredRolesKey] ?: emptySet() }

    /** Saves [score] only if it beats the current best. Returns true for a new best score. */
    suspend fun saveBestScore(score: Int): Boolean {
        var isNewBest = false
        dataStore.edit { prefs ->
            val current = prefs[bestScoreKey] ?: 0
            if (score > current) {
                prefs[bestScoreKey] = score
                isNewBest = true
            }
        }
        return isNewBest
    }

    suspend fun markRoleExplored(roleId: String) {
        dataStore.edit { prefs ->
            prefs[exploredRolesKey] = (prefs[exploredRolesKey] ?: emptySet()) + roleId
        }
    }
}
