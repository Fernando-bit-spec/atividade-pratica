# ✅ VERIFICATION CHECKLIST

Use este checklist para verificar se tudo foi instalado corretamente.

---

## 🔍 Verificação de Arquivos

### Estrutura de Pacotes - DataSources
```
app/src/main/java/com/example/atividade_pratica/datasource/local/

☐ FileDataSource.kt                 (~50 linhas)
☐ SharedPreferencesDataSource.kt    (~55 linhas)
☐ DataStoreDataSource.kt            (~60 linhas)
```

### Estrutura de Pacotes - Repository
```
app/src/main/java/com/example/atividade_pratica/repository/

☐ FileRepository.kt                 (~15 linhas)
☐ SharedPreferencesRepository.kt    (~20 linhas)
☐ DataStoreRepository.kt            (~25 linhas)
```

### Estrutura de Pacotes - ViewModel
```
app/src/main/java/com/example/atividade_pratica/viewmodel/

☐ FileViewModel.kt                  (~100 linhas)
☐ SharedPreferencesViewModel.kt     (~120 linhas)
☐ DataStoreViewModel.kt             (~120 linhas)
```

### Estrutura de Pacotes - Model
```
app/src/main/java/com/example/atividade_pratica/model/

☐ UserSettings.kt                   (~7 linhas)
```

### Estrutura de Pacotes - UI
```
app/src/main/java/com/example/atividade_pratica/ui/

☐ components/SettingsTextField.kt   (~20 linhas)
☐ screens/FileScreen.kt             (~100 linhas)
☐ screens/SharedPreferencesScreen.kt (~120 linhas)
☐ screens/DataStoreScreen.kt        (~130 linhas)
☐ theme/Theme.kt                    (já existia)
```

### Main Activity
```
app/src/main/java/com/example/atividade_pratica/

☐ MainActivity.kt                   (modificado, ~80 linhas)
```

---

## 📚 Verificação de Documentação

```
Pasta raiz do projeto:

☐ README.md                         (~600 linhas)
☐ ARCHITECTURE.md                   (~500 linhas)
☐ DIAGRAMS.md                       (~600 linhas)
☐ TESTING_GUIDE.md                  (~400 linhas)
☐ QUICK_START.md                    (~400 linhas)
☐ INDEX.md                          (~500 linhas)
☐ SUMMARY.md                        (~400 linhas)
☐ VERIFICATION.md                   (este arquivo)
```

---

## 🔧 Verificação de Dependências

### Arquivo: `gradle/libs.versions.toml`

Procure pela seção `[versions]`:
```gradle
☐ datastore = "1.1.1"                    (NOVO)
☐ kotlinxCoroutinesAndroid = "1.8.0"     (NOVO)
☐ kotlinxCoroutinesCore = "1.8.0"        (NOVO)
☐ lifecycleViewmodelCompose = "2.8.1"    (NOVO)
☐ lifecycleRuntimeCompose = "2.8.1"      (NOVO)
```

Procure pela seção `[libraries]`:
```gradle
☐ androidx-datastore-preferences        (NOVO)
☐ kotlinx-coroutines-android            (NOVO)
☐ kotlinx-coroutines-core               (NOVO)
☐ androidx-lifecycle-viewmodel-compose   (NOVO)
☐ androidx-lifecycle-runtime-compose    (NOVO)
```

### Arquivo: `app/build.gradle.kts`

Procure pela seção `dependencies`:
```gradle
☐ implementation(libs.androidx.datastore.preferences)
☐ implementation(libs.kotlinx.coroutines.android)
☐ implementation(libs.kotlinx.coroutines.core)
☐ implementation(libs.androidx.lifecycle.viewmodel.compose)
☐ implementation(libs.androidx.lifecycle.runtime.compose)
```

---

## 🏗️ Verificação de Código

### FileDataSource
```kotlin
☐ Função: saveNotes(notes: String)
☐ Função: readNotes(): String
☐ Função: deleteNotes()
☐ Usa: context.openFileOutput()
☐ Usa: context.openFileInput()
☐ Usa: withContext(Dispatchers.IO)
```

### FileViewModel
```kotlin
☐ StateFlow: notes
☐ StateFlow: savedNotes
☐ StateFlow: isLoading
☐ StateFlow: successMessage
☐ Função: updateNotes(String)
☐ Função: saveNotes()
☐ Função: loadNotes()
☐ Função: deleteNotes()
```

### DataStoreDataSource
```kotlin
☐ Extensão: Context.dataStore
☐ Função: observeSettings(): Flow<UserSettings>
☐ Função: saveSettings(UserSettings) suspend
☐ Função: clearSettings() suspend
☐ Usa: preferencesDataStore
☐ Usa: dataStore.edit()
```

### DataStoreViewModel
```kotlin
☐ Observa Flow no init: observeSettings()
☐ Transforma Flow em StateFlow via .collect()
☐ StateFlow: settings
☐ Função: updateName/updateEmail()
☐ Função: toggleDarkTheme()
☐ Função: toggleNotifications()
☐ Função: saveSettings()
☐ Função: clearSettings()
```

### MainActivity
```kotlin
☐ Removeu Greeting function
☐ Removeu GreetingPreview
☐ Adicionou AppNavigation @Composable
☐ Usa NavigationBar com 3 itens
☐ Navegação entre FileScreen, SharedPrefsScreen, DataStoreScreen
☐ Cada tela cria seu ViewModel
```

### UI Screens
```kotlin
☐ FileScreen mostra campo de texto
☐ FileScreen mostra 3 botões (Salvar, Carregar, Deletar)
☐ FileScreen exibe anotação salva
☐ SharedPreferencesScreen tem 2 campos (nome, email)
☐ SharedPreferencesScreen tem 2 switches (tema, notificações)
☐ DataStoreScreen igual + info sobre DataStore
```

---

## 🧪 Verificação de Compilação

```bash
# Execute no terminal:
cd C:\Users\IFSP\AndroidStudioProjects\atividade_pratica
.\gradlew.bat build

Resultado esperado:
☐ BUILD SUCCESSFUL in Xs
☐ 104 actionable tasks executed
☐ Sem erros de compilação
☐ Sem "FAILURE"
```

---

## 🎯 Verificação de Funcionalidade

### Aba "Arquivo"
```
☐ Campo de texto visível
☐ Botão "Salvar" funciona (com mensagem)
☐ Botão "Carregar" funciona
☐ Botão "Deletar" funciona
☐ Anotação aparece embaixo após salvar
```

### Aba "SharedPreferences"
```
☐ Campo "Nome" visível
☐ Campo "E-mail" visível
☐ Switch "Tema Escuro" funciona
☐ Switch "Notificações" funciona
☐ Botão "Salvar" persiste dados
☐ Botão "Carregar" recarrega dados
☐ Botão "Limpar" limpa tudo
☐ Dados persistem após fechar app
```

### Aba "DataStore"
```
☐ Mesma interface que SharedPreferences
☐ Info card sobre DataStore visível
☐ Botão "Salvar" persiste dados
☐ Botão "Limpar" limpa dados
☐ Dados persistem após fechar app
```

### Navegação
```
☐ 3 abas visíveis na BottomNavigationBar
☐ Abas são clicáveis
☐ Transição de tela funciona
☐ Estado preservado ao trocar aba
```

---

## 📁 Verificação de Persistência

### Arquivo Texto
```bash
# Via adb shell:
adb shell
cd /data/data/com.example.atividade_pratica/files/
ls -la

☐ Arquivo "notes.txt" existe após salvar
☐ Conteúdo da anotação está no arquivo
☐ Arquivo pode ser lido
```

### SharedPreferences
```bash
# Via Device File Explorer:
/data/data/com.example.atividade_pratica/shared_prefs/my_settings_app.xml

☐ Arquivo XML existe
☐ Contém <string name="user_name">
☐ Contém <boolean name="dark_theme">
☐ Valores são corretos
```

### DataStore
```bash
# Via Device File Explorer:
/data/data/com.example.atividade_pratica/files/datastore/user_settings.preferences_pb

☐ Arquivo .preferences_pb existe
☐ Arquivo é binário (criptografado)
☐ Arquivo cresce com dados
```

---

## 📊 Verificação Lógica

### Fluxo de Dados
```
☐ UI → ViewModel (clique no botão)
☐ ViewModel → Repository (saveSettings)
☐ Repository → DataSource (persistência)
☐ DataSource → Android API (openFileOutput)
☐ Resultado → StateFlow → UI recompõe

VERIFICAR: Mensagem de sucesso aparece
```

### StateFlow em Ação
```
☐ Ao digitar no campo, estado atualiza
☐ Ao clicar "Salvar", mensagem sucesso aparece
☐ Após 2s, mensagem desaparece
☐ Loading indicator aparece durante salvar
```

### Observe em Tempo Real (DataStore)
```
☐ Alterar valor no campo de texto
☐ Enquanto digita, estado muda (didático)
☐ Clicar "Salvar"
☐ DataStore emite novo valor
☐ ViewModel recebe via Flow
☐ UI recompõe com novo valor
```

---

## 🐛 Verificação de Erros

### Logcat
```
☐ Abrir View > Tool Windows > Logcat
☐ Pesquisar "ERROR"
☐ Não devem aparecer erros
☐ Apenas avisos normais do Android OK
```

### Build Warnings
```
☐ Build não falha por erros
☐ Build completa com "BUILD SUCCESSFUL"
☐ Lint warnings podem existir (OK)
☐ Nenhum "FAILURE"
```

---

## 🎓 Verificação de Aprendizado

```
Você consegue explicar:

☐ Por que UI não acessa persistência?
☐ Qual é a responsabilidade do ViewModel?
☐ Como Repository escolhe DataSource?
☐ Por que usar StateFlow?
☐ Por que usar suspend functions?
☐ Diferença entre Array, SharedPrefs, DataStore?
☐ Como DataStore com Flow funciona?
☐ O que é MVVM?
☐ Como Coroutines ajudam?
```

---

## 📋 Checklist Final Geral

### Arquivos de Código
```
☐ 13 arquivos Kotlin criados
☐ MainActivity.kt modificado
☐ Nenhum arquivo deletado (exceto original Greeting)
☐ Estrutura de pacotes clara
```

### Documentação
```
☐ 6 arquivos markdown criados
```

### Dependências
```
☐ DataStore adicionada
☐ Coroutines adicionadas
☐ Lifecycle Compose adicionadas
☐ Todas as dependências compilam
```

### Funcionalidade
```
☐ App compila sem erros
☐ App executa no emulador
☐ Arquivo texto funciona
☐ SharedPreferences funciona
☐ DataStore funciona
☐ Navegação entre abas funciona
☐ Dados persistem após sair do app
```

### Qualidade de Código
```
☐ Código segue padrão MVVM
☐ Separação clara de responsabilidades
☐ StateFlow usado corretamente
☐ Coroutines usadas corretamente
☐ Sem memory leaks (ViewModel escopo)
☐ Código comentado em pontos-chave
```

---

## 🚀 Pronto para:

```
☐ Executar o app
☐ Testar as 3 persistências
☐ Aprender arquitetura MVVM
☐ Estudar Coroutines
☐ Estender com novos campos
☐ Integrar Room Database
☐ Adicionar testes unitários
☐ Implementar Hilt
```

---

## ✨ Status Final

Se todos os itens acima tiverem ✅, então:

```
┌─────────────────────────────────────┐
│  ✅ PROJETO COMPLETO E FUNCIONAL    │
│  ✅ PRONTO PARA APRENDIZADO         │
│  ✅ PRONTO PARA EXECUÇÃO            │
│  ✅ PRONTO PARA EXPANSÃO            │
│                                     │
│  BUILD: ✅ SUCCESSFUL               │
│  LINT:  ✅ OK (sem erros)           │
│  DOCS:  ✅ 6 ARQUIVOS CRIADOS       │
│  CODE:  ✅ 13 ARQUIVOS CRIADOS      │
└─────────────────────────────────────┘

🎉 TUDO PRONTO PARA COMEÇAR! 🚀
```

---

## 📞 Troubleshooting

Se algum item não passou ✅:

| Problema | Solução |
|----------|---------|
| Arquivo não existe | Voltar e criar novamente |
| Build falha | `Build > Clean > Build` |
| Erro no Logcat | Ver QUICK_START.md |
| App crasha | Verificar logcat error |
| Dados não persistem | Clicar "Salvar"? |
| Arquivos não aparecem | Device File Explorer |

---

## 🎯 Próxima Etapa

1. Marque todos os ✅ acima
2. Abra o app no emulador
3. Teste as 3 persistências
4. Leia QUICK_START.md
5. Explore o código-fonte
6. Estude ARCHITECTURE.md
7. Altere algo e compile
8. Estenda o projeto!

---

**Projeto criado com sucesso! ✅**

Desenvolvido com ❤️ para Android Developers

Data: 2026-05-28

