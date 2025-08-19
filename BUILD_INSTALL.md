# 📱 WiFi Bluetooth Scanner - Comandos de Build e Instalação

## 🔧 Pré-requisitos

1. **Android Studio ou Android SDK instalado**
2. **ADB (Android Debug Bridge) configurado**
3. **Dispositivo Android conectado via USB com Depuração USB habilitada**

## 📲 Verificar dispositivo conectado

```bash
# Verificar se o dispositivo está conectado
adb devices

# Deve mostrar algo como:
# List of devices attached
# ABC123DEF456    device
```

## 🏗️ Comandos de Build

### 1. Limpar projeto
```bash
cd /home/jezuis/Desktop/std/app/native/java/scan
./gradlew clean
```

### 2. Build do APK (Debug)
```bash
# Build do APK de debug
./gradlew assembleDebug

# O APK será gerado em:
# app/build/outputs/apk/debug/app-debug.apk
```

### 3. Build do APK (Release)
```bash
# Build do APK de release
./gradlew assembleRelease

# O APK será gerado em:
# app/build/outputs/apk/release/app-release-unsigned.apk
```

## 📱 Comandos de Instalação

### 1. Instalar e executar automaticamente (Recomendado)
```bash
# Install e executa o app no dispositivo conectado
./gradlew installDebug
```

### 2. Instalação manual via ADB
```bash
# Instalar APK manualmente
adb install app/build/outputs/apk/debug/app-debug.apk

# Forçar reinstalação (caso já esteja instalado)
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

### 3. Desinstalar o app
```bash
adb uninstall com.example.wifibluetoothscanner
```

## 🚀 Comando Completo (Build + Install)

```bash
# Um comando que faz tudo: limpa, builda e instala
cd /home/jezuis/Desktop/std/app/native/java/scan && ./gradlew clean assembleDebug installDebug
```

## 🔍 Comandos de Debug

### Ver logs do app em tempo real
```bash
# Filtrar logs do nosso app
adb logcat | grep "WifiBluetoothScanner"

# Ou filtrar por tag específica
adb logcat -s "MainActivity"
```

### Iniciar o app via ADB
```bash
# Abrir o app no dispositivo
adb shell am start -n com.example.wifibluetoothscanner/.MainActivity
```

### Verificar permissões do app
```bash
# Ver permissões concedidas
adb shell dumpsys package com.example.wifibluetoothscanner | grep permission
```

## 🛠️ Resolução de Problemas

### Se o Gradle falhar:
```bash
# Limpar cache do Gradle
./gradlew --stop
rm -rf ~/.gradle/caches/
./gradlew clean build
```

### Se ADB não reconhecer o dispositivo:
```bash
# Reiniciar servidor ADB
adb kill-server
adb start-server
adb devices
```

### Verificar versão do SDK:
```bash
# No Android Studio: Tools > SDK Manager
# Ou verificar via linha de comando:
$ANDROID_HOME/tools/bin/sdkmanager --list_installed
```

## 📋 Permissões Necessárias

O app solicita as seguintes permissões automaticamente:
- `ACCESS_FINE_LOCATION` - Para escanear WiFi/Bluetooth
- `ACCESS_COARSE_LOCATION` - Para escanear WiFi/Bluetooth  
- `BLUETOOTH_SCAN` - Para escanear dispositivos Bluetooth
- `BLUETOOTH_CONNECT` - Para conectar com dispositivos Bluetooth
- `ACCESS_WIFI_STATE` - Para acessar informações WiFi
- `CHANGE_WIFI_STATE` - Para controlar WiFi

## 🎯 Comando Rápido para Teste

```bash
# Execute este comando para buildar e instalar rapidamente:
cd /home/jezuis/Desktop/std/app/native/java/scan && ./gradlew installDebug && adb shell am start -n com.example.wifibluetoothscanner/.MainActivity
```

Este comando irá:
1. ✅ Buildar o APK
2. ✅ Instalar no dispositivo
3. ✅ Abrir o app automaticamente
