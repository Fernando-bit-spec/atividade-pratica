package com.example.atividade_pratica.viewmodel

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.atividade_pratica.datasource.local.DataStoreDataSource
import com.example.atividade_pratica.model.UserSettings
import com.example.atividade_pratica.repository.DataStoreRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel para DataStore Preferences
 * Transforma Flow em StateFlow para consumo na UI
 * Implementa MVVM completo com Coroutines e StateFlow
 */
class DataStoreViewModel(application: Application) : ViewModel() {

    private val repository = DataStoreRepository(
        DataStoreDataSource(application)
    )

    // StateFlow para acesso direto na UI
    private val _settings = MutableStateFlow(UserSettings())
    val settings: StateFlow<UserSettings> = _settings.asStateFlow()

    // Estado de loading
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    // Mensagem de feedback
    private val _successMessage = MutableStateFlow("")
    val successMessage: StateFlow<String> = _successMessage.asStateFlow()

    init {
        observeSettings()
    }

    /**
     * Observa mudanças nas preferências em tempo real
     * Transforma Flow do Repository em StateFlow
     */
    private fun observeSettings() {
        viewModelScope.launch {
            repository.observeSettings().collect { settings ->
                _settings.value = settings
            }
        }
    }

    /**
     * Atualiza o nome localmente
     */
    fun updateName(name: String) {
        _settings.value = _settings.value.copy(name = name)
    }

    /**
     * Atualiza o email localmente
     */
    fun updateEmail(email: String) {
        _settings.value = _settings.value.copy(email = email)
    }

    /**
     * Alterna o tema escuro
     */
    fun toggleDarkTheme() {
        _settings.value = _settings.value.copy(
            darkThemeEnabled = !_settings.value.darkThemeEnabled
        )
    }

    /**
     * Alterna as notificações
     */
    fun toggleNotifications() {
        _settings.value = _settings.value.copy(
            notificationsEnabled = !_settings.value.notificationsEnabled
        )
    }

    /**
     * Salva as configurações no DataStore
     */
    fun saveSettings() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                repository.saveSettings(_settings.value)
                _successMessage.value = "Preferências salvas em DataStore!"
                kotlinx.coroutines.delay(2000)
                _successMessage.value = ""
            } catch (e: Exception) {
                _successMessage.value = "Erro ao salvar: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * Limpa as configurações
     */
    fun clearSettings() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                repository.clearSettings()
                _settings.value = UserSettings()
                _successMessage.value = "Preferências limpas!"
                kotlinx.coroutines.delay(2000)
                _successMessage.value = ""
            } catch (e: Exception) {
                _successMessage.value = "Erro ao limpar: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
}

