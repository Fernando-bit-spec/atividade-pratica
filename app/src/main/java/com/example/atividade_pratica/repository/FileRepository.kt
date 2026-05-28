package com.example.atividade_pratica.repository

import com.example.atividade_pratica.datasource.local.FileDataSource

/**
 * Repository responsável pela lógica de negócio da persistência de arquivo texto
 * Atua como intermediária entre ViewModel e DataSource
 */
class FileRepository(private val fileDataSource: FileDataSource) {

    suspend fun saveNotes(notes: String) {
        fileDataSource.saveNotes(notes)
    }

    suspend fun readNotes(): String {
        return fileDataSource.readNotes()
    }

    suspend fun deleteNotes() {
        fileDataSource.deleteNotes()
    }
}

