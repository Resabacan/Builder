#!/usr/bin/env bash
set -euo pipefail
RAIZ="$(cd "$(dirname "$0")/.." && pwd)"
mkdir -p "$RAIZ/salida"
find "$RAIZ/src/main/java" -name "*.java" -print0 | xargs -0 javac -encoding UTF-8 -d "$RAIZ/salida"
java -cp "$RAIZ/salida" mx.edu.patrones.Main
