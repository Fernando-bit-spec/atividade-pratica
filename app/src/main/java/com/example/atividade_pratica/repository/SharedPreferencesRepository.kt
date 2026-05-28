package com.example.atividade_pratica.repository

import com.example.atividade_pratica.datasource.local.SharedPreferencesDataSource
import com.example.atividade_pratica.model.UserSettings

/**
 * Repository para SharedPreferences
 * Centraliza a lógica de negócio
 */
class SharedPreferencesRepository(
    private val sharedPreferencesDataSource: SharedPreferencesDataSource
) {

    fun saveSettings(settings: UserSettings) {
        sharedPreferencesDataSource.saveSettings(settings)
    }

    fun loadSettings(): UserSettings {
        return sharedPreferencesDataSource.loadSettings()
    }

    fun clearSettings() {
        sharedPreferencesDataSource.clearSettings()
    }
}

