package com.example.atividade_pratica

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.atividade_pratica.ui.screens.DataStoreScreen
import com.example.atividade_pratica.ui.screens.FileScreen
import com.example.atividade_pratica.ui.screens.SharedPreferencesScreen
import com.example.atividade_pratica.ui.theme.Atividade_praticaTheme
import com.example.atividade_pratica.viewmodel.DataStoreViewModel
import com.example.atividade_pratica.viewmodel.FileViewModel
import com.example.atividade_pratica.viewmodel.SharedPreferencesViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Atividade_praticaTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
private fun AppNavigation() {
    val selectedTab = remember { mutableIntStateOf(0) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = selectedTab.intValue == 0,
                    onClick = { selectedTab.intValue = 0 },
                    icon = { Icon(Icons.Filled.Home, contentDescription = "Arquivo") },
                    label = { Text("Arquivo") }
                )
                NavigationBarItem(
                    selected = selectedTab.intValue == 1,
                    onClick = { selectedTab.intValue = 1 },
                    icon = { Icon(Icons.Filled.Settings, contentDescription = "SharedPrefs") },
                    label = { Text("SharedPrefs") }
                )
                NavigationBarItem(
                    selected = selectedTab.intValue == 2,
                    onClick = { selectedTab.intValue = 2 },
                    icon = { Icon(Icons.Filled.Info, contentDescription = "DataStore") },
                    label = { Text("DataStore") }
                )
            }
        }
    ) { innerPadding ->
        androidx.compose.foundation.layout.Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (selectedTab.intValue) {
                0 -> {
                    val fileViewModel: FileViewModel = viewModel()
                    FileScreen(fileViewModel)
                }
                1 -> {
                    val sharedPrefsViewModel: SharedPreferencesViewModel = viewModel()
                    SharedPreferencesScreen(sharedPrefsViewModel)
                }
                2 -> {
                    val dataStoreViewModel: DataStoreViewModel = viewModel()
                    DataStoreScreen(dataStoreViewModel)
                }
            }
        }
    }
}