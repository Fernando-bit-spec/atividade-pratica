# 🚀 Quick Start - MySettingsApp

## 1️⃣ Clone e Abra o Projeto

```bash
# Abra no Android Studio
File > Open > C:\Users\IFSP\AndroidStudioProjects\atividade_pratica
```

---

## 2️⃣ Sincronize as Dependências

Aguarde a sincronização do Gradle. Se problemas, execute:

```bash
File > Invalidate Caches > Invalidate and Restart
```

---

## 3️⃣ Build do Projeto

```bash
Build > Clean Project
Build > Build Project
```

Aguarde "BUILD SUCCESSFUL".

---

## 4️⃣ Execute no Emulador/Dispositivo

```bash
Run > Run 'app'
```

Ou pressione `Shift + F10`

---

## 5️⃣ Teste as Funcionalidades

### 📝 Aba "Arquivo" - File Storage
1. **Digite** uma anotação no campo de texto
2. **Clique "Salvar"** - mensagem de sucesso aparece
3. **Clique "Carregar"** - anotação recarrega
4. **Clique "Deletar"** - anotação é removida

### ⚙️ Aba "SharedPrefs" - SharedPreferences
1. **Preenchaa**:
   - Nome: "João Silva"
   - E-mail: "joao@example.com"
2. **Ative** os switches
3. **Clique "Salvar"** - mensagem confirma
4. **Saia do app** (recentes/feche)
5. **Reabra** - dados estão lá! ✅

### 💾 Aba "DataStore" - DataStore Preferences
1. **Repita** o mesmo de SharedPrefs
2. **Vantagem**: Mais seguro e moderno
3. **Extra**: Veja mensagem sobre vantagens

---

## 📁 Estrutura de Arquivos Criados

```
✅ CRIADO:
├── model/UserSettings.kt
├── datasource/local/FileDataSource.kt
├── datasource/local/SharedPreferencesDataSource.kt
├── datasource/local/DataStoreDataSource.kt
├── repository/FileRepository.kt
├── repository/SharedPreferencesRepository.kt
├── repository/DataStoreRepository.kt
├── viewmodel/FileViewModel.kt
├── viewmodel/SharedPreferencesViewModel.kt
├── viewmodel/DataStoreViewModel.kt
├── ui/components/SettingsTextField.kt
├── ui/screens/FileScreen.kt
├── ui/screens/SharedPreferencesScreen.kt
├── ui/screens/DataStoreScreen.kt
├── MainActivity.kt (atualizado)
└── README.md, ARCHITECTURE.md, TESTING_GUIDE.md
```

---

## 🎯 Como Cada Persistência Funciona

### 1. Arquivo Texto
- **Arquivo**: `/data/data/com.example.atividade_pratica/files/notes.txt`
- **Uso**: `openFileOutput()` e `openFileInput()`
- **Bom para**: Notas simples, texto puro
- **Flow**: ViewModel → Repository → FileDataSource → Context.openFileOutput()

### 2. SharedPreferences
- **Arquivo**: `/data/data/com.example.atividade_pratica/shared_prefs/my_settings_app.xml`
- **Uso**: `getSharedPreferences()` + `apply()`
- **Bom para**: Preferências simples (legado)
- **Flow**: ViewModel → Repository → SharedPreferencesDataSource → SharedPreferences

### 3. DataStore
- **Arquivo**: `/data/data/com.example.atividade_pratica/files/datastore/user_settings.preferences_pb`
- **Uso**: `preferencesDataStore` + `Flow`
- **Bom para**: Preferências modernas, secure
- **Flow**: ViewModel → Repository → DataStoreDataSource → DataStore

---

## 🔍 Ver os Arquivos Salvos

### Via Android Studio

1. **View > Tool Windows > Device File Explorer**
2. Navegue até: `/data/data/com.example.atividade_pratica/`
3. Veja:
   - `files/notes.txt` (arquivo texto)
   - `shared_prefs/my_settings_app.xml` (SharedPrefs)
   - `files/datastore/user_settings.preferences_pb` (DataStore)

### Via Terminal

```bash
# Conectar ao emulador
adb shell

# Listar arquivos
cd /data/data/com.example.atividade_pratica/files/
ls -la

# Ler arquivo de notas
cat notes.txt

# Listar SharedPreferences
cd ../shared_prefs/
cat my_settings_app.xml
```

---

## 🧪 Testar Persistência

### Teste 1: Feche e Reabra o App

1. **Arquivo**: Salve uma nota
2. **Force stop**: Settings > Apps > MySettingsApp > Force stop
3. **Reabra** o app
4. **Clique "Carregar"** em Arquivo
5. ✅ Nota deve aparecer

### Teste 2: Reinicie o Dispositivo

1. **Salve dados** em todas as abas
2. **Reinicie** o emulador
3. **Reabra** o app
4. ✅ Todos os dados devem estar lá

### Teste 3: Limpe os Dados via Settings

1. **Settings > Apps > MySettingsApp**
2. **Storage > Clear**, local data
3. **Reabra** o app
4. ✅ Todos os dados devem estar vazios

---

## 🐛 Troubleshooting

### Problema: "Gradle sync failed"
**Solução**:
```bash
File > Invalidate Caches > Invalidate and Restart
```

### Problema: "Build failed"
**Solução**:
```bash
Build > Clean Project
Build > Build Project
```

### Problema: "App crasha ao abrir"
**Solução**:
```bash
# Ver logs
View > Tool Windows > Logcat
# Procure por "Exception" ou "Error"
```

### Problema: Dados não persistem
**Verificar**:
- ✅ Clicou "Salvar"?
- ✅ Viu mensagem de sucesso?
- ✅ Não forçou o app a fechar imediatamente?

---

## 📚 Próximos Passos

Agora que domina as 3 persistências, explore:

### 1. Adicione Room Database
- Para dados estruturados (contactos, tarefas)
- Mais poderosa que SharedPreferences

### 2. Implemente Hilt
- Injeção de dependência automática
- Menos código boilerplate

### 3. Adicione Testes
- Veja `TESTING_GUIDE.md`
- Teste suas ViewModels

### 4. Criptografia Extra
- Adicione cifra para arquivo .txt
- Use EncryptedSharedPreferences

### 5. Sincronização Na Nuvem
- Firebase Realtime Database
- Sync com servidor

---

## 📖 Conceitos-Chave

### StateFlow vs Flow

```
Flow:        Geralmente em DataSource, pode não ter valor
StateFlow:   Geralmente em ViewModel, sempre tem valor
```

### suspend vs launch

```
suspend:   Função assíncrona que pode chamar outras suspend
launch:    Coroutine que NÃO retorna valor
```

### withContext vs launch

```
withContext:  Muda thread mas volta na mesma coroutine
launch:       Cria nova coroutine
```

---

## 🎓 Arquitetura Resumida

```
USER INPUT (Botão)
    ↓
ViewModel (gerencia estados com StateFlow)
    ↓
Repository (escolhe qual DataSource usar)
    ↓
DataSource (acessa persistência)
    ↓
Persistência (arquivo/SharedPrefs/DataStore)
    
OUTPUT: UI observa StateFlow e recompõe quando muda
```

---

## ✨ Recursos do App

| Funcionalidade | Aba | Tipo Persistência |
|---|---|---|
| Salvar anotação | Arquivo | File |
| Carregar anotação | Arquivo | File |
| Deletar anotação | Arquivo | File |
| Nome | SharedPrefs | SharedPreferences |
| E-mail | SharedPrefs | SharedPreferences |
| Tema escuro | SharedPrefs | SharedPreferences |
| Notificações | SharedPrefs | SharedPreferences |
| Nome | DataStore | DataStore |
| E-mail | DataStore | DataStore |
| Tema escuro | DataStore | DataStore |
| Notificações | DataStore | DataStore |

---

## 🎉 Pronto!

Agora você tem um app completo que demonstra:
- ✅ Arquitetura MVVM
- ✅ 3 tipos de persistência
- ✅ Jetpack Compose UI
- ✅ StateFlow reativo
- ✅ Coroutines assíncrono
- ✅ Separação clara de camadas

**Continue aprendendo e evoluindo! 🚀**

Dúvidas? Consulte:
- `README.md` - Visão geral completa
- `ARCHITECTURE.md` - Detalhamento técnico
- `TESTING_GUIDE.md` - Como escrever testes

