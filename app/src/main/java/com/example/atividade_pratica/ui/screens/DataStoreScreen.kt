package com.example.atividade_pratica.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.atividade_pratica.ui.components.SettingsTextField
import com.example.atividade_pratica.viewmodel.DataStoreViewModel

/**
 * Tela de preferências com DataStore Preferences
 * Arquitetura MVVM completa com StateFlow
 */
@Composable
fun DataStoreScreen(
    viewModel: DataStoreViewModel = viewModel()
) {
    val settings = viewModel.settings.collectAsState()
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
            text = "💾 DataStore Preferences",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Descrição
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Text(
                text = "DataStore é a solução moderna do Google para persistência de dados no Android. Oferece segurança, sincronização e observação em tempo real com Flow.",
                modifier = Modifier.padding(12.dp),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary
            )
        }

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

        // Campo Nome
        SettingsTextField(
            value = settings.value.name,
            onValueChange = { viewModel.updateName(it) },
            label = "Nome",
            enabled = !isLoading.value,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp)
        )

        // Campo Email
        SettingsTextField(
            value = settings.value.email,
            onValueChange = { viewModel.updateEmail(it) },
            label = "E-mail",
            enabled = !isLoading.value,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        )

        Divider(modifier = Modifier.padding(vertical = 8.dp))

        Spacer(modifier = Modifier.height(8.dp))

        // Switch Tema Escuro
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
        ) {
            Text("🌙 Tema Escuro", style = MaterialTheme.typography.bodyLarge)
            Switch(
                checked = settings.value.darkThemeEnabled,
                onCheckedChange = { viewModel.toggleDarkTheme() },
                enabled = !isLoading.value
            )
        }

        // Switch Notificações
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
        ) {
            Text("🔔 Notificações", style = MaterialTheme.typography.bodyLarge)
            Switch(
                checked = settings.value.notificationsEnabled,
                onCheckedChange = { viewModel.toggleNotifications() },
                enabled = !isLoading.value
            )
        }

        Divider(modifier = Modifier.padding(vertical = 8.dp))

        Spacer(modifier = Modifier.height(12.dp))

        // Botões de ação
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { viewModel.saveSettings() },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp),
                enabled = !isLoading.value
            ) {
                Text("💾 Salvar")
            }

            Button(
                onClick = { viewModel.clearSettings() },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp),
                enabled = !isLoading.value,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error
                )
            ) {
                Text("🗑️ Limpar")
            }
        }

        // Info sobre DataStore
        Spacer(modifier = Modifier.height(24.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = "ℹ️ Informações do DataStore",
                    style = MaterialTheme.typography.titleSmall
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "✓ Armazenamento seguro com criptografia\n✓ Observação reativa com Flow\n✓ Transações atômicas\n✓ Sem problemas de corrupção",
                    style = MaterialTheme.typography.bodySmall
                )
            }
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

