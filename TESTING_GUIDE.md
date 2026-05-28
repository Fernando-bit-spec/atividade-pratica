# 🧪 Guia de Testes para MySettingsApp

## Configuração de Testes Unitários

Para adicionar testes no seu projeto, você precisará das seguintes dependências:

### `build.gradle.kts` - adicionar ao section dependencies

```gradle
// Testing
testImplementation("junit:junit:4.13.2")
testImplementation("org.mockito.kotlin:mockito-kotlin:5.1.0")
testImplementation("org.mockito:mockito-inline:5.2.0")
testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.8.0")
testImplementation("io.mockk:mockk:1.13.8")

androidTestImplementation("androidx.test.ext:junit:1.1.5")
androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
androidTestImplementation("androidx.compose.ui:ui-test-junit4:1.6.0")
androidTestImplementation("io.mockk:mockk-android:1.13.8")
```

---

## Exemplo 1: Teste do FileViewModel

**Arquivo**: `app/src/test/java/com/example/atividade_pratica/viewmodel/FileViewModelTest.kt`

```kotlin
package com.example.atividade_pratica.viewmodel

import android.app.Application
import android.content.Context
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import com.example.atividade_pratica.datasource.local.FileDataSource
import com.example.atividade_pratica.repository.FileRepository

@OptIn(ExperimentalCoroutinesApi::class)
class FileViewModelTest {

    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var mockApplication: Application
    private lateinit var mockFileDataSource: FileDataSource
    private lateinit var fileRepository: FileRepository
    private lateinit var viewModel: FileViewModel

    @Before
    fun setup() {
        mockApplication = mockk()
        mockFileDataSource = mockk(relaxed = true)
        fileRepository = FileRepository(mockFileDataSource)
    }

    @After
    fun tearDown() {
        // Limpeza
    }

    @Test
    fun `test saveNotes updates successMessage`() = runTest {
        // Arrange
        val testNotes = "Test note content"
        coEvery { mockFileDataSource.saveNotes(testNotes) } returns Unit

        // Act
        viewModel.saveNotes()

        // Assert
        coVerify { mockFileDataSource.saveNotes(testNotes) }
    }

    @Test
    fun `test loadNotes retrieves saved notes`() = runTest {
        // Arrange
        val expectedNotes = "Loaded note"
        coEvery { mockFileDataSource.readNotes() } returns expectedNotes

        // Act
        viewModel.loadNotes()

        // Assert
        coVerify { mockFileDataSource.readNotes() }
    }

    @Test
    fun `test deleteNotes clears content`() = runTest {
        // Arrange
        coEvery { mockFileDataSource.deleteNotes() } returns Unit

        // Act
        viewModel.deleteNotes()

        // Assert
        coVerify { mockFileDataSource.deleteNotes() }
    }
}
```

---

## Exemplo 2: Teste do SharedPreferencesViewModel

**Arquivo**: `app/src/test/java/com/example/atividade_pratica/viewmodel/SharedPreferencesViewModelTest.kt`

```kotlin
package com.example.atividade_pratica.viewmodel

import android.app.Application
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import com.example.atividade_pratica.datasource.local.SharedPreferencesDataSource
import com.example.atividade_pratica.model.UserSettings
import com.example.atividade_pratica.repository.SharedPreferencesRepository

@OptIn(ExperimentalCoroutinesApi::class)
class SharedPreferencesViewModelTest {

    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()

    private val mockSharedPrefsDataSource: SharedPreferencesDataSource = mockk(relaxed = true)
    private lateinit var repository: SharedPreferencesRepository
    private lateinit var viewModel: SharedPreferencesViewModel

    @Before
    fun setup() {
        repository = SharedPreferencesRepository(mockSharedPrefsDataSource)
    }

    @Test
    fun `test updateName updates state`() = runTest {
        // Arrange
        val testName = "João Silva"

        // Act
        viewModel.updateName(testName)

        // Assert
        assert(viewModel.settings.value.name == testName)
    }

    @Test
    fun `test toggleDarkTheme inverts boolean`() = runTest {
        // Arrange
        val initialState = viewModel.settings.value.darkThemeEnabled

        // Act
        viewModel.toggleDarkTheme()

        // Assert
        assert(viewModel.settings.value.darkThemeEnabled == !initialState)
    }

    @Test
    fun `test saveSettings calls repository`() = runTest {
        // Arrange
        val settings = UserSettings(name = "Test", email = "test@example.com")
        coEvery { mockSharedPrefsDataSource.saveSettings(settings) } returns Unit

        // Act
        viewModel.saveSettings()

        // Assert
        coVerify { mockSharedPrefsDataSource.saveSettings(any()) }
    }
}
```

---

## Exemplo 3: Teste do DataStoreDataSource

**Arquivo**: `app/src/test/java/com/example/atividade_pratica/datasource/DataStoreDataSourceTest.kt`

```kotlin
package com.example.atividade_pratica.datasource

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import com.example.atividade_pratica.datasource.local.DataStoreDataSource
import com.example.atividade_pratica.model.UserSettings

@OptIn(ExperimentalCoroutinesApi::class)
class DataStoreDataSourceTest {

    private lateinit var mockContext: Context
    private lateinit var dataStoreDataSource: DataStoreDataSource

    @Before
    fun setup() {
        mockContext = mockk()
    }

    @Test
    fun `test observeSettings returns correct data`() = runTest {
        // Este teste requer contexto real ou mock complexo
        // Normalmente seria feito com androidTest

        // Arrange
        val expectedSettings = UserSettings(
            name = "Test User",
            email = "test@example.com",
            darkThemeEnabled = true,
            notificationsEnabled = false
        )

        // Act & Assert
        // Verificar que Flow emite UserSettings
    }

    @Test
    fun `test saveSettings persists data`() = runTest {
        // Arrange
        val settings = UserSettings(
            name = "John",
            email = "john@example.com",
            darkThemeEnabled = false,
            notificationsEnabled = true
        )

        // Act
        // dataStoreDataSource.saveSettings(settings)

        // Assert
        // Verificar que dados foram persistidos
    }
}
```

---

## Exemplo 4: Teste de Repository

**Arquivo**: `app/src/test/java/com/example/atividade_pratica/repository/FileRepositoryTest.kt`

```kotlin
package com.example.atividade_pratica.repository

import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import com.example.atividade_pratica.datasource.local.FileDataSource

@OptIn(ExperimentalCoroutinesApi::class)
class FileRepositoryTest {

    private lateinit var mockFileDataSource: FileDataSource
    private lateinit var repository: FileRepository

    @Before
    fun setup() {
        mockFileDataSource = mockk()
        repository = FileRepository(mockFileDataSource)
    }

    @Test
    fun `test saveNotes delegates to dataSource`() = runTest {
        // Arrange
        val notes = "Test note"
        coEvery { mockFileDataSource.saveNotes(notes) } returns Unit

        // Act
        repository.saveNotes(notes)

        // Assert
        coVerify(exactly = 1) { mockFileDataSource.saveNotes(notes) }
    }

    @Test
    fun `test readNotes returns dataSource result`() = runTest {
        // Arrange
        val expectedNotes = "Saved note"
        coEvery { mockFileDataSource.readNotes() } returns expectedNotes

        // Act
        val result = repository.readNotes()

        // Assert
        assert(result == expectedNotes)
    }

    @Test
    fun `test deleteNotes delegates to dataSource`() = runTest {
        // Arrange
        coEvery { mockFileDataSource.deleteNotes() } returns Unit

        // Act
        repository.deleteNotes()

        // Assert
        coVerify(exactly = 1) { mockFileDataSource.deleteNotes() }
    }
}
```

---

## Exemplo 5: Teste de Integração (Android Test)

**Arquivo**: `app/src/androidTest/java/com/example/atividade_pratica/FileScreenTest.kt`

```kotlin
package com.example.atividade_pratica

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import org.junit.Rule
import org.junit.Test
import com.example.atividade_pratica.ui.screens.FileScreen

class FileScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testFileScreenRendersCorrectly() {
        composeTestRule.setContent {
            FileScreen()
        }

        // Verificar que elementos estão presentes
        composeTestRule.onNodeWithTag("notes_input").assertExists()
        composeTestRule.onNodeWithTag("save_button").assertExists()
        composeTestRule.onNodeWithTag("load_button").assertExists()
    }

    @Test
    fun testSaveButtonClickable() {
        composeTestRule.setContent {
            FileScreen()
        }

        // Digitar no campo de texto
        composeTestRule.onNodeWithTag("notes_input")
            .performTextInput("Test note")

        // Clicar no botão Salvar
        composeTestRule.onNodeWithTag("save_button")
            .performClick()

        // Verificar mensagem de sucesso
        composeTestRule.onNodeWithTag("success_message")
            .assertExists()
    }
}
```

---

## Executar Testes

### Testes Unitários

```bash
# No Android Studio
Build > Clean Project
Build > Run Tests

# Via terminal
./gradlew test
```

### Testes de Instrumentação (Android)

```bash
# No Android Studio
Run > Run 'androidTest'

# Via terminal
./gradlew connectedAndroidTest
```

---

## Boas Práticas para Testes

✅ **Arrange-Act-Assert**: Preparar, executar, verificar  
✅ **Nomes descritivos**: `test_saveNotes_updates_successMessage`  
✅ **Um conceito por teste**: Cada teste verifica uma coisa  
✅ **Mocks para dependências**: Isolar unidade em teste  
✅ **Não testar UI diretamente**: Testar ViewModel e lógica  
✅ **Coverage > 70%**: Meta realista de cobertura  

---

## Cobertura de Testes

Para gerar relatório de cobertura:

```bash
# Gerar relatório
./gradlew testDebugUnitTestCoverage

# Abrir relatório em build/reports/coverage/
```

---

Este é um guia inicial. Conforme o projeto cresce, adicione:
- Testes de Repository
- Testes de DataSource com contexto real
- Testes de integração end-to-end
- Snapshot tests para Compose

