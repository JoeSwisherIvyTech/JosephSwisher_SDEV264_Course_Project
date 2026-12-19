package com.example.josephswisher_sdev264_courseproject.data

import android.util.Log
import androidx.datastore.core.DataStore
import androidx.datastore.core.IOException
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import com.example.josephswisher_sdev264_courseproject.model.BoardTheme
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

data class UserPreferences(
    val infiniteModeTheme: BoardTheme,
    val dailyModeTheme: BoardTheme
)

class UserPreferencesRepository(
    private val dataStore: DataStore<Preferences>
) {
    private companion object {
        val INFINITE_MODE_THEME = stringPreferencesKey("infinite_mode_theme")
        val DAILY_MODE_THEME = stringPreferencesKey("daily_mode_theme")
        const val TAG = "UserPreferencesRepo"
    }

    val userPreferencesFlow: Flow<UserPreferences> = dataStore.data
        .catch {
            if(it is IOException) {
                Log.e(TAG, "Error reading preferences", it)
                emit(emptyPreferences())
            }
        }
        .map { preferences ->
            val infiniteTheme = preferences[INFINITE_MODE_THEME] ?: BoardTheme.YELLOW.name
            val dailyTheme = preferences[DAILY_MODE_THEME] ?: BoardTheme.BLUE.name

            UserPreferences(infiniteModeTheme = BoardTheme.valueOf(infiniteTheme),
                dailyModeTheme = BoardTheme.valueOf(dailyTheme))
        }

    suspend fun saveInfiniteModeTheme(infiniteModeTheme: String) {
        dataStore.edit { preferences ->
            preferences[INFINITE_MODE_THEME] = infiniteModeTheme
        }
    }
    suspend fun saveDailyModeTheme(dailyModeTheme: String) {
        dataStore.edit { preferences ->
            preferences[DAILY_MODE_THEME] = dailyModeTheme
        }
    }
}