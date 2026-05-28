package com.example.atividade_pratica.repository

import com.example.atividade_pratica.datasource.local.DataStoreDataSource
import com.example.atividade_pratica.model.UserSettings
import kotlinx.coroutines.flow.Flow

/**
 * Repository para DataStore Preferences
 * Desacopla a UI da camada de persistência
 */
class DataStoreRepository(private val dataStoreDataSource: DataStoreDataSource) {

    /**
     * Retorna Flow das preferências
     */
    fun observeSettings(): Flow<UserSettings> {
        return dataStoreDataSource.observeSettings()
    }

    /**
     * Salva as preferências
     */
    suspend fun saveSettings(settings: UserSettings) {
        dataStoreDataSource.saveSettings(settings)
    }

    /**
     * Limpa as preferências
     */
    suspend fun clearSettings() {
        dataStoreDataSource.clearSettings()
    }
}

