# WiFi Bluetooth Scanner
### 📡 Aplicativo Android para Scanner Avançado de Sinais de Rede

[![Android](https://img.shields.io/badge/Android-7.0%2B-green.svg)](https://developer.android.com)
[![Java](https://img.shields.io/badge/Java-Android-orange.svg)](https://www.java.com)
[![Material Design](https://img.shields.io/badge/Material%20Design-3-blue.svg)](https://material.io)

## 🎯 **Visão Geral**

Aplicativo Android completo desenvolvido em Java que oferece funcionalidades avançadas de escaneamento e análise de sinais de rede, incluindo WiFi, Bluetooth, dispositivos de rede local e torres celulares de operadoras móveis.

## ✨ **Principais Funcionalidades**

- 📶 **Scanner WiFi** - Detecção completa de redes sem fio com informações técnicas
- 🔵 **Scanner Bluetooth** - Descoberta de dispositivos Bluetooth próximos
- 🌐 **Scanner de Rede Local** - Detecção de dispositivos na LAN via ping/ARP
- 📡 **Scanner de Torres Celulares** - Informações de operadoras móveis brasileiras
- ⚙️ **Configurações** - Personalização do comportamento do app
- ℹ️ **Informações** - Detalhes sobre o aplicativo

## 🛠️ **Tecnologias Utilizadas**

- **Linguagem:** Java
- **SDK:** Android API 24-34 (Android 7.0-14)
- **Design:** Material Design 3 com cores dinâmicas
- **Arquitetura:** Single Activity com TabLayout
- **Componentes:** RecyclerView, SwipeRefreshLayout, Material Cards

## 📱 **Compilação e Instalação**

### **Pré-requisitos**
- Android Studio Arctic Fox ou superior
- JDK 8 ou superior
- Android SDK API 24-34
- Dispositivo Android ou emulador

### **Comandos de Build**

```bash
# Compilar APK de debug
./gradlew assembleDebug

# Compilar APK de release
./gradlew assembleRelease

# Gerar AAB para Play Store
./gradlew bundleRelease

# Instalar no dispositivo conectado
./gradlew installDebug

# Limpar build
./gradlew clean
```

### **📦 Arquivos Gerados**

| Arquivo | Tamanho | Localização | Uso |
|---------|---------|-------------|-----|
| **APK Release** | 4.5 MB | `app/build/outputs/apk/release/` | Instalação direta |
| **AAB Release** | 4.0 MB | `app/build/outputs/bundle/release/` | Google Play Store |

## 📡 **Funcionalidades Detalhadas**

### **📶 WiFi Scanner**
- Detecção automática de redes WiFi
- SSID, BSSID, força do sinal (dBm)
- Frequência (2.4GHz/5GHz) e canal
- Tipo de segurança (WPA3, WPA2, WPA, WEP, Aberta)
- Qualidade visual do sinal com cores

### **🔵 Bluetooth Scanner**
- Descoberta de dispositivos Bluetooth
- Nome, endereço MAC, tipo de dispositivo
- Status de pareamento
- Classe do dispositivo

### **🌐 Network Scanner**
- Escaneamento de dispositivos na rede local
- Detecção via ping (192.168.x.1-254)
- Resolução de endereços MAC
- Identificação de fabricantes (OUI)
- Tempo de resposta

### **📡 Cellular Scanner (NOVO!)**
- **Operadoras brasileiras:** TIM, Claro, Vivo, Oi, Algar
- **Tipos de rede:** 2G, 3G, 4G, 5G
- **Informações técnicas:** Cell ID, LAC, MCC-MNC
- **Força do sinal:** dBm com qualidade colorizada
- **Status:** Torre conectada vs. vizinha

## 🎨 **Interface Moderna**

- **Material Design 3** com cores dinâmicas
- **6 abas principais:** WiFi, Bluetooth, Rede, Celular, Config, Sobre
- **Cards elevados** com informações organizadas
- **Swipe-to-refresh** em todas as abas
- **Indicadores visuais** de qualidade de sinal

## 🔐 **Permissões Necessárias**

```xml
<uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
<uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION" />
<uses-permission android:name="android.permission.BLUETOOTH_SCAN" />
<uses-permission android:name="android.permission.BLUETOOTH_CONNECT" />
<uses-permission android:name="android.permission.READ_PHONE_STATE" />
```

## 🎯 **Operadoras Celulares Detectadas**

| Operadora | MNC | Tecnologias |
|-----------|-----|-------------|
| **TIM** | 02, 03, 04 | 2G, 3G, 4G, 5G |
| **Claro** | 05 | 2G, 3G, 4G, 5G |
| **Vivo** | 06, 10, 11 | 2G, 3G, 4G, 5G |
| **Oi** | 16, 17 | 2G, 3G, 4G |
| **Algar** | 23 | 3G, 4G |
| **Sercomtel** | 18 | 3G, 4G |

## 🔍 **Qualidade de Sinal Visual**

- 🟢 **Verde:** Excelente (-70 dBm ou melhor)
- 🟡 **Amarelo:** Bom (-70 a -85 dBm)
- 🟠 **Laranja:** Regular (-85 a -100 dBm)
- 🔴 **Vermelho:** Fraco (abaixo de -100 dBm)

## 🧪 **Testado Em**

- ✅ Samsung Galaxy A15 (SM-A155M) - Android 14
- ✅ Emulador Android Studio (API 24-34)
- ✅ Dispositivos com Android 7.0 até 14

## 📋 **Manual Completo**

Para instruções detalhadas de uso, consulte o arquivo [MANUAL.md](MANUAL.md) que inclui:
- Guia passo-a-passo de uso
- Solução de problemas
- Especificações técnicas completas
- Requisitos do sistema

## 🏗️ **Estrutura do Código**

```
src/main/java/com/example/wifibluetoothscanner/
├── MainActivity.java           # Controlador principal
├── *Adapter.java              # Adapters para RecyclerView
├── CellularScanner.java       # Scanner de torres celulares
├── NetworkScanner.java        # Scanner de rede local
├── CellTower.java             # Modelo de torre celular
└── NetworkDevice.java         # Modelo de dispositivo de rede
```

## 🚀 **Como Usar**

1. **Instale** o APK no dispositivo Android
2. **Conceda todas as permissões** solicitadas
3. **Navegue pelas abas** para diferentes tipos de scan
4. **Arraste para baixo** para atualizar resultados
5. **Toque nos itens** para ver detalhes adicionais

## 🔄 **Próximas Funcionalidades**

- [ ] Histórico de escaneamentos
- [ ] Exportação de dados (CSV/JSON)
- [ ] Gráficos de sinal em tempo real
- [ ] Scanner de portas de rede
- [ ] Mapa de cobertura celular

## 📄 **Licença**

Desenvolvido para fins educacionais e demonstração. Livre para uso e modificação.

---

**🎉 Scanner completo de sinais para Android - WiFi, Bluetooth, Rede Local e Torres Celulares!**
