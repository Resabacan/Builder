#!/usr/bin/env bash
set -euo pipefail
RAIZ="$(cd "$(dirname "$0")/.." && pwd)"
mkdir -p "$RAIZ/salida-pruebas"
find "$RAIZ/src" -name "*.java" -print0 | xargs -0 javac -encoding UTF-8 -d "$RAIZ/salida-pruebas"
java -ea -cp "$RAIZ/salida-pruebas" mx.edu.patrones.PruebasProyecto
java -ea -cp "$RAIZ/salida-pruebas" mx.edu.patrones.PruebasFactoryMethod
