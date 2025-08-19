# 📁 Git Setup - WiFi Bluetooth Scanner

## 🚀 **Como usar este repositório**

### 📋 **Arquivos Incluídos no Git:**
✅ Código fonte Java  
✅ Layouts XML  
✅ Recursos (strings, cores, ícones)  
✅ Configurações Gradle  
✅ Documentação (README, MANUAL, etc.)  
✅ Scripts utilitários  

### 🚫 **Arquivos Ignorados (.gitignore):**
❌ Arquivos de build (`/build/`, `*.apk`, `*.aab`)  
❌ Arquivos grandes (> 90MB)  
❌ Cache e arquivos temporários  
❌ Configurações locais (`local.properties`)  
❌ Arquivos IDE (`.idea/`, `*.iml`)  

---

## ⚡ **Setup Rápido**

### 1️⃣ **Primeiro Clone:**
```bash
git clone <seu-repositorio>
cd wifi-bluetooth-scanner
```

### 2️⃣ **Verificar Arquivos:**
```bash
# Verificar se não há arquivos grandes
./check-file-sizes.sh
```

### 3️⃣ **Build do Projeto:**
```bash
# Limpar e compilar
./gradlew clean
./gradlew assembleDebug

# Instalar no dispositivo
./gradlew installDebug
```

---

## 📦 **Comandos Git Úteis**

### 🔍 **Antes de Commit:**
```bash
# Verificar status
git status

# Verificar arquivos grandes
./check-file-sizes.sh

# Ver o que será commitado
git diff --staged
```

### 📝 **Commit Básico:**
```bash
# Adicionar arquivos (exceto os ignorados)
git add .

# Commit com mensagem
git commit -m "feat: implementar scanner de torres celulares"

# Push para o repositório
git push origin main
```

### 🏷️ **Tags para Releases:**
```bash
# Criar tag da versão
git tag -a v1.0 -m "Versão 1.0 - Scanner completo"

# Push das tags
git push origin --tags
```

---

## 🔧 **Estrutura para Git**

```
📁 wifi-bluetooth-scanner/
├── 📁 app/
│   ├── 📁 src/main/
│   │   ├── 📁 java/               # ✅ Incluído
│   │   ├── 📁 res/                # ✅ Incluído
│   │   └── AndroidManifest.xml    # ✅ Incluído
│   ├── build.gradle               # ✅ Incluído
│   └── 📁 build/                  # ❌ Ignorado
├── 📁 gradle/                     # ✅ Incluído
├── build.gradle                   # ✅ Incluído
├── settings.gradle                # ✅ Incluído
├── gradlew                        # ✅ Incluído
├── gradlew.bat                    # ✅ Incluído
├── .gitignore                     # ✅ Incluído
├── README.md                      # ✅ Incluído
├── MANUAL.md                      # ✅ Incluído
├── BUILD_INFO.md                  # ✅ Incluído
├── ENTREGA_FINAL.md               # ✅ Incluído
├── check-file-sizes.sh            # ✅ Incluído
└── 📁 .git/                       # Git metadata
```

---

## 🛡️ **Proteções Implementadas**

### 📏 **Limite de Tamanho:**
- Arquivos > 90MB são automaticamente ignorados
- Script `check-file-sizes.sh` verifica antes do commit
- Build files (.apk, .aab) são sempre ignorados

### 🔒 **Arquivos Sensíveis:**
- Keystore files (*.jks, *.keystore) ignorados
- Configurações locais ignoradas
- Senhas e chaves não são commitadas

### 🧹 **Limpeza Automática:**
- Cache files ignorados
- Temporary files ignorados
- IDE configuration files ignorados

---

## 💡 **Boas Práticas**

### ✅ **Fazer:**
- Sempre executar `./check-file-sizes.sh` antes do commit
- Usar mensagens de commit descritivas
- Crear branches para features grandes
- Fazer commits pequenos e frequentes
- Testar o build antes do push

### ❌ **Evitar:**
- Committar arquivos de build
- Committar arquivos grandes sem Git LFS
- Committar configurações locais
- Fazer commits muito grandes
- Committar código que não compila

---

## 🚀 **Fluxo de Desenvolvimento**

### 🔄 **Ciclo Básico:**
```bash
1. git pull origin main           # Atualizar
2. # Fazer alterações no código
3. ./check-file-sizes.sh          # Verificar arquivos
4. git add .                      # Adicionar mudanças
5. git commit -m "descrição"      # Committar
6. ./gradlew assembleDebug        # Testar build
7. git push origin main           # Enviar
```

### 🌿 **Usando Branches:**
```bash
# Criar nova feature
git checkout -b feature/nova-funcionalidade

# Trabalhar na feature
git add .
git commit -m "feat: nova funcionalidade"

# Voltar para main e merge
git checkout main
git merge feature/nova-funcionalidade
git push origin main
```

---

## 📊 **Monitoramento**

### 📈 **Estatísticas do Repo:**
```bash
# Ver tamanho do repositório
du -sh .git/

# Arquivos mais pesados
git ls-files | xargs ls -l | sort -k5 -rn | head -10

# Histórico de commits
git log --oneline --graph
```

### 🔍 **Debug de Problemas:**
```bash
# Verificar o que está sendo ignorado
git status --ignored

# Ver arquivos trackeados
git ls-files

# Limpar cache do git (se necessário)
git rm -r --cached .
git add .
```

---

## 🎯 **Resumo**

✅ **.gitignore configurado** para projetos Android  
✅ **Script de verificação** de arquivos grandes  
✅ **Proteção contra commits** de arquivos > 90MB  
✅ **Documentação completa** para Git  
✅ **Boas práticas** implementadas  

**🚀 Pronto para usar Git com segurança!**
