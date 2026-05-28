package com.example.atividade_pratica.datasource.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.atividade_pratica.model.UserSettings
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Extensão para criar DataStore Preferences
private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_settings")

/**
 * DataSource responsável pela persistência com DataStore Preferences
 * Utiliza Flow, StateFlow e Coroutines
 */
class DataStoreDataSource(private val context: Context) {

    companion object {
        private val KEY_NAME = stringPreferencesKey("user_name")
        private val KEY_EMAIL = stringPreferencesKey("user_email")
        private val KEY_DARK_THEME = booleanPreferencesKey("dark_theme")
        private val KEY_NOTIFICATIONS = booleanPreferencesKey("notifications")
    }

    private val dataStore = context.dataStore

    /**
     * Retorna um Flow que emite as preferências do usuário
     * Flow permite observar mudanças em tempo real
     */
    fun observeSettings(): Flow<UserSettings> {
        return dataStore.data.map { preferences ->
            UserSettings(
                name = preferences[KEY_NAME] ?: "",
                email = preferences[KEY_EMAIL] ?: "",
                darkThemeEnabled = preferences[KEY_DARK_THEME] ?: false,
                notificationsEnabled = preferences[KEY_NOTIFICATIONS] ?: false
            )
        }
    }

    /**
     * Salva as preferências do usuário de forma assíncrona
     */
    suspend fun saveSettings(settings: UserSettings) {
        dataStore.edit { preferences ->
            preferences[KEY_NAME] = settings.name
            preferences[KEY_EMAIL] = settings.email
            preferences[KEY_DARK_THEME] = settings.darkThemeEnabled
            preferences[KEY_NOTIFICATIONS] = settings.notificationsEnabled
        }
    }

    /**
     * Limpa todas as preferências
     */
    suspend fun clearSettings() {
        dataStore.edit { preferences ->
            preferences.clear()
        }
    }
}

