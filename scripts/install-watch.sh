#!/usr/bin/env bash
set -euo pipefail

# Helper para compilar e instalar o WearGuitar no Google Pixel Watch 5 via ADB Wi-Fi.
# Uso:
#   1) Primeiro pareamento: ./scripts/install-watch.sh pair <IP:PORTA_PAREAMENTO> <CODIGO_6_DIGITOS>
#   2) Conectar e instalar: ./scripts/install-watch.sh install <IP:PORTA_CONEXAO>

export JAVA_HOME="${JAVA_HOME:-/opt/homebrew/opt/openjdk@21}"
export PATH="$JAVA_HOME/bin:$PATH"

ROOT_DIR="$(cd "$(dirname "$0")/.." && pwd)"
APK_PATH="$ROOT_DIR/app/build/outputs/apk/debug/app-debug.apk"
APP_ID="com.bigmilk.guitar"

case "${1:-}" in
  pair)
    if [ $# -lt 3 ]; then
      echo "Uso: $0 pair <IP:PORTA_PAREAMENTO> <CODIGO>"
      exit 1
    fi
    adb pair "$2" "$3"
    ;;
  install)
    if [ $# -ge 2 ]; then
      adb connect "$2"
    fi
    cd "$ROOT_DIR"
    ./gradlew assembleDebug
    if [ $# -ge 2 ]; then
      adb -s "$2" install -r "$APK_PATH"
      adb -s "$2" shell am start -n "$APP_ID/com.fernando.wearguitar.MainActivity"
    else
      adb install -r "$APK_PATH"
      adb shell am start -n "$APP_ID/com.fernando.wearguitar.MainActivity"
    fi
    echo "BigMilkGuitar instalado e aberto no relógio!"
    ;;
  *)
    echo "Uso:"
    echo "  $0 pair <IP:PORTA_PAREAMENTO> <CODIGO_6_DIGITOS>"
    echo "  $0 install [IP:PORTA_CONEXAO]"
    exit 1
    ;;
esac
