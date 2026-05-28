# 📱 MySettingsApp - Arquitectura MVVM Completa

## 🎯 Visão Geral

**MySettingsApp** é um aplicativo Android que demonstra as **3 principais formas de persistência de dados** no Android, implementando a **arquitetura MVVM** com **separação clara de responsabilidades**.

### ✨ Tecnologias Utilizadas

- **Kotlin** - Linguagem moderna para Android
- **Jetpack Compose** - UI declarativa com Material 3
- **MVVM** - Arquitetura recomendada pelo Google
- **StateFlow** - Gerenciamento reactivo de estado
- **Coroutines** - Programação assíncrona
- **DataStore Preferences** - Persistência segura moderna
- **SharedPreferences** - Persistência tradicional
- **Arquivo Texto** - Persistência básica com FileOutputStream

---

## 🏗️ Arquitetura do Projeto

### Camadas

```
┌─────────────────────────────────────────────────┐
│         UI LAYER (Jetpack Compose)              │
│  - FileScreen                                   │
│  - SharedPreferencesScreen                      │
│  - DataStoreScreen                              │
└────────────────────┬────────────────────────────┘
                     │
┌────────────────────▼────────────────────────────┐
│       VIEWMODEL LAYER (State Management)         │
│  - FileViewModel                                │
│  - SharedPreferencesViewModel                   │
│  - DataStoreViewModel                           │
└────────────────────┬────────────────────────────┘
                     │
┌────────────────────▼────────────────────────────┐
│        REPOSITORY LAYER (Business Logic)        │
│  - FileRepository                               │
│  - SharedPreferencesRepository                  │
│  - DataStoreRepository                          │
└────────────────────┬────────────────────────────┘
                     │
┌────────────────────▼────────────────────────────┐
│      DATASOURCE LAYER (Data Access)             │
│  - FileDataSource                               │
│  - SharedPreferencesDataSource                  │
│  - DataStoreDataSource                          │
└────────────────────┬────────────────────────────┘
                     │
┌────────────────────▼────────────────────────────┐
│    PERSISTENCE LAYER (Storage Backend)          │
│  - openFileOutput/openFileInput                 │
│  - SharedPreferences                            │
│  - DataStore Preferences                        │
└─────────────────────────────────────────────────┘
```

### Fluxo de Dados

```
USER ACTION (UI)
      ↓
   ViewModel (StateFlow)
      ↓
   Repository (Lógica de Negócio)
      ↓
   DataSource (Acesso aos dados)
      ↓
   Persistência (Arquivo/SharedPrefs/DataStore)
```

---

## 📁 Estrutura de Pacotes

```
app/src/main/java/com/example/atividade_pratica/
├── MainActivity.kt                          # Navigação entre telas
├── model/
│   └── UserSettings.kt                      # Data class com as preferências
├── datasource/
│   └── local/
│       ├── FileDataSource.kt                # Arquivo de texto
│       ├── SharedPreferencesDataSource.kt   # SharedPreferences
│       └── DataStoreDataSource.kt           # DataStore
├── repository/
│   ├── FileRepository.kt
│   ├── SharedPreferencesRepository.kt
│   └── DataStoreRepository.kt
├── viewmodel/
│   ├── FileViewModel.kt
│   ├── SharedPreferencesViewModel.kt
│   └── DataStoreViewModel.kt
└── ui/
    ├── components/
    │   └── SettingsTextField.kt             # Componente reutilizável
    ├── screens/
    │   ├── FileScreen.kt                    # Tela de arquivo
    │   ├── SharedPreferencesScreen.kt       # Tela de SharedPrefs
    │   └── DataStoreScreen.kt               # Tela de DataStore
    └── theme/
        ├── Color.kt
        ├── Type.kt
        └── Theme.kt
```

---

## 🔧 Dependências Principais

```toml
# Compose e UI
androidx-activity-compose = "1.12.2"
androidx-compose-material3 = "Material 3"
androidx-lifecycle-viewmodel-compose = "2.8.1"
androidx-lifecycle-runtime-compose = "2.8.1"

# Coroutines
kotlinx-coroutines-android = "1.8.0"
kotlinx-coroutines-core = "1.8.0"

# DataStore
androidx-datastore-preferences = "1.1.1"
```

---

## 📋 PARTE 1: Persistência com Arquivo Texto

### Implementação

#### 1. FileDataSource
- Usa `context.openFileOutput()` para salvar
- Usa `context.openFileInput()` para ler
- Arquivo: `notes.txt` no diretório interno
- Operações em coroutine (IO thread)

#### 2. FileRepository
- Intermediária entre ViewModel e DataSource
- Apenas chama os métodos do DataSource

#### 3. FileViewModel
- Gerencia estado com `StateFlow`
- `notes`: conteúdo em edição
- `savedNotes`: conteúdo salvo no arquivo
- `isLoading`: estado de carregamento
- Métodos: `saveNotes()`, `loadNotes()`, `deleteNotes()`

#### 4. FileScreen
- Campo de texto para digitação
- Botão "Salvar"
- Botão "Carregar"
- Botão "Deletar"
- Área exibindo anotação salva

### Fluxo de Uso

1. Usuário digita anotação
2. `FileViewModel.updateNotes()` atualiza estado local
3. Clica "Salvar"
4. `FileViewModel.saveNotes()` → `FileRepository` → `FileDataSource`
5. Arquivo é salvo em `context.filesDir/notes.txt`
6. Clica "Carregar"
7. `FileViewModel.loadNotes()` lê do arquivo

---

## ⚙️ PARTE 2: Persistência com SharedPreferences

### Implementação

#### 1. SharedPreferencesDataSource
- Usa `context.getSharedPreferences()`
- Chaves: `user_name`, `user_email`, `dark_theme`, `notifications`
- Métodos: `saveSettings()`, `loadSettings()`, `clearSettings()`
- Usa `apply()` para salvar de forma assíncrona

#### 2. SharedPreferencesRepository
- Centraliza lógica de negócio
- Apenas chama métodos do DataSource

#### 3. SharedPreferencesViewModel
- Similar ao FileViewModel
- Além de `StateFlow`, gerencia switches (tema/notificações)
- Métodos: `toggleDarkTheme()`, `toggleNotifications()`

#### 4. SharedPreferencesScreen
- 4 inputs: Nome, E-mail
- 2 switches: Tema Escuro, Notificações
- 3 botões: Salvar, Carregar, Limpar

### Dados Persistidos

```
SharedPreferences "my_settings_app"
├── user_name: String
├── user_email: String
├── dark_theme: Boolean
└── notifications: Boolean
```

---

## 💾 PARTE 3: Persistência com DataStore Preferences

### Por que DataStore?

✅ **Segurança**: Criptografia automática  
✅ **Reatividade**: Usa `Flow` para observar mudanças  
✅ **Confiabilidade**: Transações atômicas  
✅ **Moderno**: Substitui SharedPreferences  
✅ **Type-safe**: Sem problemas de strings

### Implementação

#### 1. DataStoreDataSource
- Extensão do Context: `context.dataStore`
- Criada automaticamente com `preferencesDataStore`
- Armazena em: `/data/data/com/example/atividade_pratica/files/datastore/user_settings.preferences_pb`
- Retorna `Flow<UserSettings>` em tempo real

#### 2. DataStoreRepository
- Expõe `Flow<UserSettings>` do DataSource
- Provides `observeSettings()`, `saveSettings()`, `clearSettings()`

#### 3. DataStoreViewModel
- **Transforma Flow em StateFlow**
- Observa mudanças com `repository.observeSettings().collect()`
- Qualquer alteração externa é refletida na UI automaticamente

#### 4. DataStoreScreen
- UI idêntica ao SharedPreferences
- Inclui informações sobre as vantagens do DataStore

### Diferença: Flow vs StateFlow

```
Flow (DataSource)
├─ Lazy - não emite até ter observador
├─ Sem estado - não tem valor atual
└─ Assíncrono - ideal para backend

StateFlow (ViewModel)
├─ Eager - sempre tem valor
├─ Com estado - emite último valor para novo observador
└─ Ideal para UI - pode usar collectAsState()
```

---

## 🎨 Componentes Reutilizáveis

### SettingsTextField
```kotlin
@Composable
fun SettingsTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    enabled: Boolean = true,
    modifier: Modifier = Modifier.fillMaxWidth()
)
```

---

## 🧪 Fluxos de Teste

### Teste 1: Arquivo Texto
1. Escreva uma anotação
2. Clique "Salvar"
3. Saia e retorne ao app
4. Clique "Carregar"
5. ✅ Anotação deve aparecer

### Teste 2: SharedPreferences
1. Preenchaa todo formulário
2. Ative os switches
3. Clique "Salvar"
4. Mate o app (recente)
5. Abra novamente
6. ✅ Dados devem estar preservados

### Teste 3: DataStore
1. Repita mesmo que SharedPreferences
2. Teste mudança automática de estado
3. ✅ DataStore devem suportar observação em tempo real

---

## 📱 Como Executar

### Pré-requisitos
- Android Studio Hedgehog ou superior
- SDK 24 ou superior
- Gradle 8.0+

### Passos
1. Clone o repositório
2. Abra em Android Studio
3. Aguarde indexação
4. Execute `Build > Build Project`
5. Execute em dispositivo/emulador virtual

### Build via Terminal
```bash
cd C:\Users\IFSP\AndroidStudioProjects\atividade_pratica
.\gradlew.bat build
```

---

## 🎓 Conceitos-Chave

### MVVM (Model-View-ViewModel)

- **Model**: `UserSettings` - dados puros
- **View**: Screens Compose - UI apenas
- **ViewModel**: Gerencia estado e coordena lógica

### StateFlow vs SharedFlow

```
StateFlow
├─ Sempre tem valor
├─ Emite para novos colecionadores
├─ Ideal para estado da UI
└─ Replacia MutableLiveData

SharedFlow
├─ Sem valor padrão
├─ Não emite para novos colecionadores
├─ Ideal para eventos
└─ Semelhante ao PublishSubject do RxJava
```

### Separação de Responsabilidades

| Camada | O que faz | O que NÃO faz |
|--------|-----------|--------------|
| **UI** | Exibe dados, captura eventos | Acessa persistência |
| **ViewModel** | Gerencia estado, coordena | Acessa UI diretamente |
| **Repository** | Lógica de negócio, escolhe fonte | Acessa UI |
| **DataSource** | Lê/escreve dados | Lógica de negócio |

---

## 🔐 Boas Práticas Implementadas

✅ **Separação de Responsabilidades**: Cada camada tem responsabilidade clara  
✅ **Reactive Programming**: StateFlow para reatividade  
✅ **Coroutines**: Operações de I/O em thread apropriada  
✅ **Type Safety**: Data classes sobre Maps genéricos  
✅ **Testes**: ViewModels sem dependências do Android  
✅ **Modularidade**: Componentes reutilizáveis  
✅ **Documentação**: Comentários em código importante  

---

## 📚 Recursos Adicionais

### DataStore vs SharedPreferences

| Aspecto | DataStore | SharedPreferences |
|---------|-----------|------------------|
| Segurança | Criptografia automática | Sem criptografia |
| Performance | Otimizado | Pode ser lento |
| Reatividade | Flow nativo | Listeners |
| API | Type-safe | String-based |
| Transações | Atômicas | Não |
| Status | **Recomendado** | Legado |

### Quando usar cada persistência?

| Tipo | Uso | Exemplo |
|------|-----|---------|
| **Arquivo Texto** | Dados simples, raramente atualizados | Notas, configurações |
| **SharedPreferences** | Preferências do usuário (legado) | Tema, linguagem |
| **DataStore** | Preferências do usuário (moderno) | Todos os novos projetos |
| **Room Database** | Dados estruturados, relacionais | Contatos, transações |

---

## 🚀 Próximos Passos

1. **Adicionar Room Database**: Para dados mais complexos
2. **Implementar Injeção de Dependência**: Hilt
3. **Testes Unitários**: ViewModel testing
4. **Testes de Integração**: DataSource testing
5. **Encriptação**: Adicionar cifra para arquivo texto

---

## 📞 Suporte

Para dúvidas sobre arquitetura MVVM ou persistência no Android, consulte:

- [Android Architecture Components](https://developer.android.com/topic/architecture)
- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [DataStore Documentation](https://developer.android.com/topic/libraries/architecture/datastore)
- [Kotlin Coroutines](https://developer.android.com/kotlin/coroutines)

---

## 📄 Licença

Projeto educacional desenvolvido para demonstração de boas práticas em Android.

---

**Desenvolvido com ❤️ para Android Developers**

