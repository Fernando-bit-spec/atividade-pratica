package com.example.atividade_pratica.viewmodel

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.atividade_pratica.datasource.local.FileDataSource
import com.example.atividade_pratica.repository.FileRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel responsável pelo gerenciamento de estado da persistência de arquivo texto
 * Utiliza StateFlow para reatividade
 */
class FileViewModel(application: Application) : ViewModel() {

    private val fileRepository = FileRepository(FileDataSource(application))

    // Estado do conteúdo da nota
    private val _notes = MutableStateFlow("")
    val notes: StateFlow<String> = _notes.asStateFlow()

    // Estado da nota salva (para exibição)
    private val _savedNotes = MutableStateFlow("")
    val savedNotes: StateFlow<String> = _savedNotes.asStateFlow()

    // Estado de loading
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    // Estado de mensagem de sucesso
    private val _successMessage = MutableStateFlow("")
    val successMessage: StateFlow<String> = _successMessage.asStateFlow()

    init {
        loadNotes()
    }

    /**
     * Atualiza o estado local da nota durante a digitação
     */
    fun updateNotes(newNotes: String) {
        _notes.value = newNotes
    }

    /**
     * Salva a nota no arquivo de texto
     */
    fun saveNotes() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                fileRepository.saveNotes(_notes.value)
                _savedNotes.value = _notes.value
                _successMessage.value = "Anotação salva com sucesso!"
                // Limpar mensagem após 2 segundos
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
     * Carrega a nota salva do arquivo de texto
     */
    fun loadNotes() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val loadedNotes = fileRepository.readNotes()
                _notes.value = loadedNotes
                _savedNotes.value = loadedNotes
            } catch (e: Exception) {
                _successMessage.value = "Erro ao carregar: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * Deleta a nota
     */
    fun deleteNotes() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                fileRepository.deleteNotes()
                _notes.value = ""
                _savedNotes.value = ""
                _successMessage.value = "Anotação deletada!"
                kotlinx.coroutines.delay(2000)
                _successMessage.value = ""
            } catch (e: Exception) {
                _successMessage.value = "Erro ao deletar: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
}

