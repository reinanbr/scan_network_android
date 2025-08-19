# 📱 Manual do WiFi Bluetooth Scanner
## Scanner Avançado de Sinais e Redes

### 📋 **Índice**
1. [Informações Gerais](#informações-gerais)
2. [Requisitos do Sistema](#requisitos-do-sistema)
3. [Instalação](#instalação)
4. [Permissões Necessárias](#permissões-necessárias)
5. [Funcionalidades](#funcionalidades)
6. [Como Usar](#como-usar)
7. [Especificações Técnicas](#especificações-técnicas)
8. [Solução de Problemas](#solução-de-problemas)
9. [Arquivos de Distribuição](#arquivos-de-distribuição)

---

## 📱 **Informações Gerais**

**Nome:** WiFi Bluetooth Scanner
**Versão:** 1.0
**Desenvolvido em:** Java para Android
**Tamanho:** ~4.5 MB (APK) / ~4.0 MB (AAB)
**Compatibilidade:** Android 7.0+ (API 24-34)

### 🎯 **Descrição**
Aplicativo completo para escaneamento e análise de sinais de rede, incluindo WiFi, Bluetooth, dispositivos de rede local e torres de celular. Interface moderna com Material Design 3 e funcionalidades avançadas de detecção de sinais.

---

## 🔧 **Requisitos do Sistema**

- **Sistema Operacional:** Android 7.0 (API 24) ou superior
- **RAM:** Mínimo 2GB recomendado
- **Armazenamento:** 50MB de espaço livre
- **Conectividade:** WiFi, Bluetooth, rede móvel
- **Localização:** GPS/AGPS para funcionalidades completas

---

## 📦 **Instalação**

### **Opção 1: APK (Instalação Direta)**
1. Baixe o arquivo `app-release-unsigned.apk`
2. Habilite "Fontes desconhecidas" nas configurações do Android
3. Toque no arquivo APK para instalar
4. Siga as instruções na tela

### **Opção 2: AAB (Google Play Store)**
1. Use o arquivo `app-release.aab` para publicação na Play Store
2. Publique através do Google Play Console
3. Usuários instalam normalmente pela Play Store

---

## 🛡️ **Permissões Necessárias**

O aplicativo solicita as seguintes permissões:

| Permissão | Finalidade | Obrigatória |
|-----------|------------|-------------|
| `ACCESS_FINE_LOCATION` | Localização precisa para WiFi e celular | ✅ Sim |
| `ACCESS_COARSE_LOCATION` | Localização aproximada | ✅ Sim |
| `BLUETOOTH_SCAN` | Escaneamento de dispositivos Bluetooth | ✅ Sim |
| `BLUETOOTH_CONNECT` | Conexão com dispositivos Bluetooth | ✅ Sim |
| `READ_PHONE_STATE` | Informações de torres celulares | ✅ Sim |

**⚠️ Importante:** Todas as permissões são essenciais para o funcionamento completo do aplicativo.

---

## 🚀 **Funcionalidades**

### **📶 1. Scanner WiFi**
- **Detecção automática** de redes WiFi próximas
- **Informações detalhadas:**
  - Nome da rede (SSID)
  - Endereço MAC (BSSID)
  - Força do sinal (dBm)
  - Frequência (2.4GHz/5GHz)
  - Canal utilizado
  - Tipo de segurança
  - Qualidade do sinal (Excelente/Bom/Regular/Fraco)

### **🔵 2. Scanner Bluetooth**
- **Descoberta de dispositivos** Bluetooth próximos
- **Informações exibidas:**
  - Nome do dispositivo
  - Endereço MAC
  - Tipo de dispositivo
  - Status de pareamento
  - Força do sinal
  - Classe do dispositivo

### **🌐 3. Scanner de Rede Local**
- **Detecção de dispositivos** na rede local
- **Funcionalidades:**
  - Escaneamento por ping (192.168.x.1-254)
  - Resolução de endereços MAC
  - Identificação de fabricantes
  - Detecção de dispositivos ativos
  - Tempo de resposta

### **📡 4. Scanner de Torres Celulares (NOVO!)**
- **Detecção de operadoras** móveis brasileiras
- **Informações completas:**
  - Nome da operadora (TIM, Claro, Vivo, Oi, etc.)
  - Tipo de rede (2G, 3G, 4G, 5G)
  - Código da operadora (MCC-MNC)
  - Cell ID e LAC
  - Força do sinal com qualidade colorida
  - Frequência (quando disponível)
  - Status de conexão (Conectado/Torre Vizinha)

### **⚙️ 5. Configurações**
- Intervalo de escaneamento automático
- Configurações de notificação
- Opções de interface
- Configurações de localização

### **ℹ️ 6. Sobre**
- Informações do aplicativo
- Versão e build
- Desenvolvedor
- Licenças

---

## 📖 **Como Usar**

### **🚀 Iniciando o Aplicativo**
1. **Abra o aplicativo** WiFi Bluetooth Scanner
2. **Conceda todas as permissões** solicitadas
3. **Aguarde a inicialização** dos serviços

### **📶 Escaneando WiFi**
1. Toque na aba **"WiFi"**
2. **Arraste para baixo** para atualizar
3. Aguarde os resultados aparecerem
4. Toque em uma rede para ver detalhes

### **🔵 Escaneando Bluetooth**
1. Toque na aba **"Bluetooth"**
2. Certifique-se que o Bluetooth está **habilitado**
3. **Arraste para baixo** para descobrir dispositivos
4. Aguarde a conclusão do escaneamento

### **🌐 Escaneando Rede Local**
1. Toque na aba **"Rede"**
2. Certifique-se de estar **conectado ao WiFi**
3. **Arraste para baixo** para iniciar escaneamento
4. Aguarde a detecção de dispositivos (pode levar alguns minutos)

### **📡 Escaneando Torres Celulares**
1. Toque na aba **"Celular"**
2. **Arraste para baixo** para escanear torres
3. Visualize informações da torre conectada
4. Veja torres vizinhas detectadas

### **🎨 Interface**
- **Cartões coloridos** indicam qualidade do sinal
- **Verde:** Sinal excelente/bom
- **Laranja:** Sinal regular
- **Vermelho:** Sinal fraco
- **Borda verde:** Dispositivo/torre conectada

---

## 🔧 **Especificações Técnicas**

### **Arquitetura**
- **Linguagem:** Java
- **SDK:** Android API 24-34
- **Design:** Material Design 3
- **Arquitetura:** Single Activity com TabLayout

### **Componentes Principais**
```
MainActivity.java          - Controlador principal
WifiAdapter.java           - Adapter para redes WiFi
BluetoothDeviceAdapter.java - Adapter para dispositivos Bluetooth
NetworkDeviceAdapter.java  - Adapter para dispositivos de rede
CellTowerAdapter.java      - Adapter para torres celulares
CellularScanner.java       - Scanner de torres móveis
NetworkScanner.java        - Scanner de rede local
```

### **APIs Utilizadas**
- `WifiManager` - Escaneamento WiFi
- `BluetoothAdapter` - Descoberta Bluetooth
- `TelephonyManager` - Informações celulares
- `NetworkInterface` - Rede local
- `LocationManager` - Localização

### **Bibliotecas**
- Material Design Components
- AndroidX Support Libraries
- RecyclerView
- SwipeRefreshLayout

---

## ⚠️ **Solução de Problemas**

### **📶 WiFi não funciona**
- Verifique se o WiFi está habilitado
- Conceda permissões de localização
- Reinicie o aplicativo

### **🔵 Bluetooth não encontra dispositivos**
- Certifique-se que o Bluetooth está ativo
- Verifique permissões de localização
- Torne dispositivos detectáveis

### **🌐 Rede local não detecta dispositivos**
- Conecte-se a uma rede WiFi
- Aguarde mais tempo (escaneamento é lento)
- Verifique se há dispositivos ativos na rede

### **📡 Torres celulares não aparecem**
- Conceda permissão de telefone
- Verifique se há cobertura móvel
- Reinicie o aplicativo

### **🔄 App trava ou fecha**
- Limpe o cache do aplicativo
- Reinicie o dispositivo
- Reinstale o aplicativo

---

## 📦 **Arquivos de Distribuição**

### **📱 APK (Instalação Direta)**
```
Arquivo: app-release-unsigned.apk
Tamanho: 4.5 MB
Localização: /app/build/outputs/apk/release/
Uso: Instalação direta em dispositivos Android
```

### **🏪 AAB (Google Play Store)**
```
Arquivo: app-release.aab
Tamanho: 4.0 MB
Localização: /app/build/outputs/bundle/release/
Uso: Publicação na Google Play Store
```

### **🔨 Como Compilar**
```bash
# APK Debug
./gradlew assembleDebug

# APK Release
./gradlew assembleRelease

# AAB Release
./gradlew bundleRelease

# Instalar no dispositivo
./gradlew installDebug
```

---

## 📊 **Estatísticas do Projeto**

- **Linhas de código:** ~3.000+
- **Arquivos Java:** 12
- **Layouts XML:** 8
- **Permissões:** 5
- **Funcionalidades:** 6 abas principais
- **Tempo de desenvolvimento:** Iterativo

---

## 🎯 **Características Únicas**

✅ **Interface Material You** moderna e intuitiva
✅ **Scanner completo** - WiFi, Bluetooth, Rede, Celular
✅ **Detecção de operadoras brasileiras** automática
✅ **Informações técnicas detalhadas** para cada tipo de sinal
✅ **Qualidade visual** com cores baseadas na força do sinal
✅ **Atualização manual** com swipe-to-refresh
✅ **Tratamento de permissões** robusto
✅ **Compatibilidade** com Android 7.0 até 14

---

## 👨‍💻 **Suporte e Desenvolvimento**

Este aplicativo foi desenvolvido como uma solução completa para análise de sinais de rede. Para sugestões, melhorias ou problemas, o código-fonte está totalmente documentado e pode ser facilmente expandido.

### **Possíveis Melhorias Futuras:**
- Histórico de escaneamentos
- Exportação de dados
- Gráficos de sinal em tempo real
- Scanner de portas de rede
- Análise de espectro WiFi
- Mapa de cobertura celular

---

**📅 Última atualização:** 18 de Agosto de 2025
**🏷️ Versão do manual:** 1.0
