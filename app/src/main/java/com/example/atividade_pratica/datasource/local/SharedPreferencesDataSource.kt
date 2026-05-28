package com.example.atividade_pratica.datasource.local

import android.content.Context
import android.content.SharedPreferences
import com.example.atividade_pratica.model.UserSettings

/**
 * DataSource responsável pela persistência com SharedPreferences
 * Utiliza getSharedPreferences(), edit(), putString(), putBoolean(), apply()
 */
class SharedPreferencesDataSource(context: Context) {

    companion object {
        private const val PREFS_NAME = "my_settings_app"
        private const val KEY_NAME = "user_name"
        private const val KEY_EMAIL = "user_email"
        private const val KEY_DARK_THEME = "dark_theme"
        private const val KEY_NOTIFICATIONS = "notifications"
    }

    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    /**
     * Salva as preferências do usuário
     * @param settings Objeto contendo as preferências
     */
    fun saveSettings(settings: UserSettings) {
        sharedPreferences.edit().apply {
            putString(KEY_NAME, settings.name)
            putString(KEY_EMAIL, settings.email)
            putBoolean(KEY_DARK_THEME, settings.darkThemeEnabled)
            putBoolean(KEY_NOTIFICATIONS, settings.notificationsEnabled)
            apply()
        }
    }

    /**
     * Carrega as preferências do usuário
     * @return Objeto UserSettings com as preferências salvas
     */
    fun loadSettings(): UserSettings {
        return UserSettings(
            name = sharedPreferences.getString(KEY_NAME, "") ?: "",
            email = sharedPreferences.getString(KEY_EMAIL, "") ?: "",
            darkThemeEnabled = sharedPreferences.getBoolean(KEY_DARK_THEME, false),
            notificationsEnabled = sharedPreferences.getBoolean(KEY_NOTIFICATIONS, false)
        )
    }

    /**
     * Limpa todas as preferências salvas
     */
    fun clearSettings() {
        sharedPreferences.edit().clear().apply()
    }
}

