package com.example.atividade_pratica.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.atividade_pratica.viewmodel.FileViewModel
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

/**
 * Tela de gerenciamento de anotações com persistência em arquivo texto
 */
@Composable
fun FileScreen(viewModel: FileViewModel = viewModel()) {
    val notes = viewModel.notes.collectAsState()
    val savedNotes = viewModel.savedNotes.collectAsState()
    val isLoading = viewModel.isLoading.collectAsState()
    val successMessage = viewModel.successMessage.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // Título
        Text(
            text = "📝 Gerenciar Anotações",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Mensagem de sucesso
        if (successMessage.value.isNotEmpty()) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer
                )
            ) {
                Text(
                    text = successMessage.value,
                    modifier = Modifier.padding(12.dp),
                    color = MaterialTheme.colorScheme.tertiary
                )
            }
        }

        // Campo de entrada para anotação
        OutlinedTextField(
            value = notes.value,
            onValueChange = { viewModel.updateNotes(it) },
            label = { Text("Digite sua anotação") },
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp),
            enabled = !isLoading.value,
            maxLines = 5
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Botões de ação
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { viewModel.saveNotes() },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp),
                enabled = !isLoading.value && notes.value.isNotEmpty()
            ) {
                Text("💾 Salvar")
            }

            Button(
                onClick = { viewModel.loadNotes() },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp),
                enabled = !isLoading.value
            ) {
                Text("📂 Carregar")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = { viewModel.deleteNotes() },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            enabled = !isLoading.value && savedNotes.value.isNotEmpty(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.error
            )
        ) {
            Text("🗑️ Deletar Anotação")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Divider()

        Spacer(modifier = Modifier.height(16.dp))

        // Área de exibição da anotação salva
        Text(
            text = "Anotação Salva:",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 120.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Text(
                text = if (savedNotes.value.isEmpty()) "Nenhuma anotação salva" else savedNotes.value,
                modifier = Modifier.padding(12.dp),
                style = MaterialTheme.typography.bodyMedium
            )
        }

        // Loading indicator
        if (isLoading.value) {
            Spacer(modifier = Modifier.height(16.dp))
            CircularProgressIndicator(
                modifier = Modifier
                    .align(androidx.compose.ui.Alignment.CenterHorizontally)
            )
        }
    }
}

