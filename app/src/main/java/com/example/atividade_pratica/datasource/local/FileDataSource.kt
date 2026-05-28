package com.example.atividade_pratica.datasource.local

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * DataSource responsável pela persistência de notas usando arquivo de texto
 * Utiliza openFileOutput() e openFileInput() para armazenamento interno
 */
class FileDataSource(private val context: Context) {

    companion object {
        private const val NOTES_FILE = "notes.txt"
    }

    /**
     * Salva uma anotação no arquivo de texto no armazenamento interno
     * @param notes Texto da anotação a ser salva
     */
    suspend fun saveNotes(notes: String) = withContext(Dispatchers.IO) {
        try {
            context.openFileOutput(NOTES_FILE, Context.MODE_PRIVATE).use { fileOutput ->
                fileOutput.write(notes.toByteArray())
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    /**
     * Lê a anotação salva no arquivo de texto
     * @return Conteúdo do arquivo ou string vazia se não existir
     */
    suspend fun readNotes(): String = withContext(Dispatchers.IO) {
        return@withContext try {
            context.openFileInput(NOTES_FILE).use { fileInput ->
                fileInput.bufferedReader().readText()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            ""
        }
    }

    /**
     * Deleta o arquivo de notas
     */
    suspend fun deleteNotes() = withContext(Dispatchers.IO) {
        try {
            context.deleteFile(NOTES_FILE)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}

