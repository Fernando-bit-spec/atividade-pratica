package com.example.atividade_pratica.model

data class UserSettings(
    val notes: String = "",
    val name: String = "",
    val email: String = "",
    val darkThemeEnabled: Boolean = false,
    val notificationsEnabled: Boolean = false
)

