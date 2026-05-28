# 🏗️ Detalhamento da Arquitetura MVVM

## Interação entre Camadas

### 1. UI Layer → ViewModel

```kotlin
// FileScreen.kt (UI)
@Composable
fun FileScreen(viewModel: FileViewModel = viewModel()) {
    val notes = viewModel.notes.collectAsState()  // Observa StateFlow
    
    Button(onClick = { viewModel.saveNotes() })  // Chama função do ViewModel
}
```

**O que acontece:**
- `viewModel()` cria instância via `ViewModelFactory`
- `collectAsState()` converte `StateFlow` em `State` (recomposição)
- Clique no botão chama `viewModel.saveNotes()`

---

### 2. ViewModel → Repository

```kotlin
// FileViewModel.kt
class FileViewModel(application: Application) : ViewModel() {
    private val fileRepository = FileRepository(FileDataSource(application))
    
    fun saveNotes() {
        viewModelScope.launch {  // Coroutine em escopo do ViewModel
            _isLoading.value = true
            try {
                fileRepository.saveNotes(_notes.value)  // Chama Repository
                _successMessage.value = "Salvo!"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
```

**O que acontece:**
- `viewModelScope.launch`: Cria coroutine que cancela quando ViewModel é destruído
- `_isLoading.value = true`: Atualiza StateFlow, UI recompõe
- Chama `fileRepository.saveNotes()`
- Captura resultado e atualiza UI via StateFlow

---

### 3. Repository → DataSource

```kotlin
// FileRepository.kt
class FileRepository(private val fileDataSource: FileDataSource) {
    suspend fun saveNotes(notes: String) {
        fileDataSource.saveNotes(notes)  // Chama DataSource
    }
}
```

**O que acontece:**
- Repository é apenas intermediária
- Pode adicionar lógica (validação, transformação)
- Chama DataSource específico

---

### 4. DataSource → Persistência

```kotlin
// FileDataSource.kt
suspend fun saveNotes(notes: String) = withContext(Dispatchers.IO) {
    context.openFileOutput("notes.txt", Context.MODE_PRIVATE).use { fileOutput ->
        fileOutput.write(notes.toByteArray())
    }
}
```

**O que acontece:**
- `withContext(Dispatchers.IO)`: Muda para thread de I/O
- `openFileOutput()`: API do Android para escrever arquivo
- Arquivo salvo em: `/data/data/com.example.atividade_pratica/files/notes.txt`

---

## Fluxo Completo: Do Clique à Persistência

```
1. USUÁRIO CLICA BOTÃO
   └─> FileScreen.kt: onClick { viewModel.saveNotes() }

2. VIEWMODEL INICIA COROUTINE
   └─> FileViewModel.saveNotes()
       └─> viewModelScope.launch
           └─> Repository.saveNotes(notes)

3. REPOSITORY CHAMA DATASOURCE
   └─> FileRepository.saveNotes()
       └─> DataSource.saveNotes()

4. DATASOURCE PERSISTE DADOS
   └─> FileDataSource.saveNotes()
       └─> context.openFileOutput()
           └─> arquivo escrito em disco

5. VOLTA PARA VIEWMODEL
   └─> Coroutine retorna
   └─> _successMessage.value = "Salvo!"

6. UI RECOMPÕE
   └─> collectAsState() vê mudança
   └─> Card exibe mensagem
   └─> Após 2s, limpa mensagem

RESULTADO: Interface reativa e responsiva
```

---

## Caso Especial: DataStore com Flow

DataStore é diferente porque retorna dados continuamente:

### Arquitetura DataStore

```
UI (collectAsState)
  ↑
  │ Flow<UserSettings>
  │
ViewModel (transforma em StateFlow)
  ↑
  │ Flow<UserSettings>
  │
Repository
  ↑
  │ Flow<UserSettings>
  │
DataSource
  ↑
  │
DataStore (protofile binário + criptografia)
```

### Implementação DataStore

```kotlin
// DataStoreDataSource.kt
fun observeSettings(): Flow<UserSettings> {
    return dataStore.data.map { preferences ->
        UserSettings(
            name = preferences[KEY_NAME] ?: "",
            email = preferences[KEY_EMAIL] ?: "",
            darkThemeEnabled = preferences[KEY_DARK_THEME] ?: false,
            notificationsEnabled = preferences[KEY_NOTIFICATIONS] ?: false
        )
    }
}
```

**Explicação:**
- `dataStore.data`: Flow<Preferences> nativo do DataStore
- `.map`: Transforma Preferences em UserSettings
- Resultado: Flow<UserSettings>

### Consumindo Flow no ViewModel

```kotlin
// DataStoreViewModel.kt
private fun observeSettings() {
    viewModelScope.launch {
        repository.observeSettings().collect { settings ->
            _settings.value = settings  // Atualiza StateFlow
        }
    }
}
```

**Explicação:**
- `repository.observeSettings()`: Retorna Flow<UserSettings>
- `.collect()`: Coleta cada emissão do Flow
- `_settings.value = settings`: Atualiza StateFlow
- UI observa StateFlow e recompõe quando muda

---

## Por que esta arquitetura?

### 1. Separação de Responsabilidades

```
Problema sem arquitetura:
Activity → SharedPreferences diretamente ❌
Resultado: Código acoplado, difícil de testar

Solução MVVM:
UI ---> ViewModel ---> Repository ---> DataSource ---> Persistência ✅
Resultado: Cada camada tem responsabilidade específica
```

### 2. Reusabilidade

```kotlin
// Mesmo ViewModel pode usar diferentes DataSources
class UserRepository(
    dataSource: FileDataSource  // ou SharedPreferencesDataSource, ou DataStoreDataSource
) { ... }

// UI não muda, apenas muda a implementação da persistência!
```

### 3. Testabilidade

```kotlin
// Fácil criar mock de Repository para testar ViewModel
@Test
fun testSaveNotes() {
    val mockRepository = mockk<FileRepository>()
    val viewModel = FileViewModel(mockRepository)
    
    viewModel.saveNotes()
    
    verify { mockRepository.saveNotes(any()) }
}
```

### 4. Observabilidade

```kotlin
// StateFlow permite observar mudanças em tempo real
val flow = viewModel.notes
flow.collect { newNotes ->
    println("Notas mudaram: $newNotes")
}
```

---

## StateFlow vs LiveData

|  | StateFlow | LiveData |
|---|-----------|----------|
| **Binding** | Coroutines | Lifecycle aware |
| **Valor Padrão** | Obrigatório | Opcional |
| **Observar sem Bind** | Sim | Precisa de LifecycleOwner |
| **Scope** | Coroutine | Activity |
| **Novo Observador** | Recebe último valor | Pode não receber |
| **Status** | ✅ Recomendado | Legado |

```kotlin
// LiveData (antigo)
class OldViewModel : ViewModel() {
    val name = MutableLiveData("João")
}

// StateFlow (novo)
class NewViewModel : ViewModel() {
    val name = MutableStateFlow("João")
}
```

---

## Ciclo de Vida do ViewModel

```
Activity/Fragment criado
        ↓
ViewModelFactory.create()
        ↓
ViewModel.init { observeSettings() }  // Começa observar
        ↓
UI renderiza
        ↓
↑ ↓ (usuário interage, dados mudam, UI recompõe)
↑ ↓
        ↓
Activity/Fragment destruído
        ↓
ViewModel.onCleared()  // Cancela coroutines
        ↓
ViewModel destruído
```

---

## Exemplo Prático: Salvar e Carregar com DataStore

### Passo 1: UI Dispara Ação

```kotlin
// DataStoreScreen.kt
Button(onClick = { viewModel.saveSettings() }) {
    Text("Salvar")
}
```

### Passo 2: ViewModel Inicia Coroutine

```kotlin
// DataStoreViewModel.kt
fun saveSettings() {
    viewModelScope.launch {
        _isLoading.value = true
        try {
            repository.saveSettings(_settings.value)
            _successMessage.value = "Salvo!"
        } finally {
            _isLoading.value = false
        }
    }
}
```

### Passo 3: Repository Chama DataSource

```kotlin
// DataStoreRepository.kt
suspend fun saveSettings(settings: UserSettings) {
    dataStoreDataSource.saveSettings(settings)
}
```

### Passo 4: DataSource Persiste no DataStore

```kotlin
// DataStoreDataSource.kt
suspend fun saveSettings(settings: UserSettings) {
    dataStore.edit { preferences ->
        preferences[KEY_NAME] = settings.name
        preferences[KEY_EMAIL] = settings.email
        preferences[KEY_DARK_THEME] = settings.darkThemeEnabled
        preferences[KEY_NOTIFICATIONS] = settings.notificationsEnabled
    }
}
```

### Passo 5: Flow Emite Nova Informação

```
DataStore detecta mudança →
DataSource emite novo UserSettings via Flow →
Repository passa para ViewModel →
ViewModel atualiza _settings (StateFlow) →
UI observa collectAsState() →
Recompõe automaticamente
```

### Resultado Final

```kotlin
// A UI vê a mudança automaticamente:
@Composable
fun DataStoreScreen(viewModel: DataStoreViewModel) {
    val settings = viewModel.settings.collectAsState()
    
    // Quando salvar, esta seção recompõe com o novo valor:
    Text(settings.value.name)  // Atualizado automaticamente!
}
```

---

## Debugging

### Verificar StateFlow em Tempo Real

```kotlin
// No ViewModel:
fun debugSettings() {
    viewModelScope.launch {
        settings.collect { settings ->
            Log.d("DataStoreDebug", "Settings: $settings")
        }
    }
}
```

### Verificar Arquivo Texto

```bash
# Via adb shell
adb shell
cd /data/data/com.example.atividade_pratica/files/
cat notes.txt
```

### Verificar SharedPreferences

```bash
# Via Android Studio Device File Explorer:
# /data/data/com.example.atividade_pratica/shared_prefs/my_settings_app.xml
```

### Verificar DataStore

```bash
# Arquivo binário criptografado:
# /data/data/com.example.atividade_pratica/files/datastore/user_settings.preferences_pb
```

---

## Performance

### DataStore vs SharedPreferences

```
OPERAÇÃO        DATASTORE           SHAREDPREFS
─────────────────────────────────────────────
Leitura         < 1ms               < 1ms
Escrita         1-5ms (transação)   0.1-1ms
Observação      Real-time (Flow)    Listeners
Segurança       Criptografado       Plain text
```

### Otimizações Aplicadas

✅ Coroutines de I/O: Não bloqueia thread principal  
✅ ViewModelScope: Coroutines canceladas com ViewModel  
✅ StateFlow: Sem emissões duplicadas  
✅ LazyColumns: UI apenas renderiza itens visíveis  

---

## Conclusão

Esta arquitetura MVVM fornece:

1. **Separação clara** de responsabilidades
2. **Reatividade** com StateFlow e Flow
3. **Testabilidade** sem dependências do Android
4. **Reutilização** de componentes
5. **Escalabilidade** para projetos maiores

Próximos passos para evolução:
- Injeção de Dependência (Hilt)
- Testes Unitários
- Testes de Integração
- Implementar Room Database

