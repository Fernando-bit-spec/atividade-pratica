package com.example.atividade_pratica.viewmodel

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.atividade_pratica.datasource.local.SharedPreferencesDataSource
import com.example.atividade_pratica.model.UserSettings
import com.example.atividade_pratica.repository.SharedPreferencesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel para SharedPreferences
 * Gerencia estado com StateFlow
 */
class SharedPreferencesViewModel(application: Application) : ViewModel() {

    private val repository = SharedPreferencesRepository(
        SharedPreferencesDataSource(application)
    )

    // Estado das preferências
    private val _settings = MutableStateFlow(UserSettings())
    val settings: StateFlow<UserSettings> = _settings.asStateFlow()

    // Estado de loading
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    // Mensagem de feedback
    private val _successMessage = MutableStateFlow("")
    val successMessage: StateFlow<String> = _successMessage.asStateFlow()

    init {
        loadSettings()
    }

    /**
     * Atualiza o nome
     */
    fun updateName(name: String) {
        _settings.value = _settings.value.copy(name = name)
    }

    /**
     * Atualiza o email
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
     * Salva as configurações
     */
    fun saveSettings() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                repository.saveSettings(_settings.value)
                _successMessage.value = "Preferências salvas com sucesso!"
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
     * Carrega as configurações salvas
     */
    fun loadSettings() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val loadedSettings = repository.loadSettings()
                _settings.value = loadedSettings
            } catch (e: Exception) {
                _successMessage.value = "Erro ao carregar: ${e.message}"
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

