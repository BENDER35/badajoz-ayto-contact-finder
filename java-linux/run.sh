#!/bin/bash
# Script de ejecución para la versión Java (Linux/cross-platform)
# Badajoz Ayuntamiento Contact Search

set -e

# Directorios
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_DIR="$(dirname "$SCRIPT_DIR")"
OUTPUT_DIR="${PROJECT_DIR}/output"

# Cre directorio de salida si no existe
mkdir -p "$OUTPUT_DIR"

# Parsear argumentos
DOMAIN=""
REFERENCE=""
OFFLINE=false
URL_ARG=""

while [[ $# -gt 0 ]]; do
    case "$1" in
        -d|--domain)
            DOMAIN="$2"
            shift 2
            ;;
        -r|--reference)
            REFERENCE="$2"
            shift 2
            ;;
        --offline)
            OFFLINE=true
            shift
            ;;
        --url)
            URL_ARG="$2"
            shift 2
            ;;
        --help|-h)
            echo "Uso: $0 [opciones]"
            echo ""
            echo "Opciones:"
            echo "  -d, --domain DOMINIO      Dominio o entidad a buscar (ej. ayto-badajoz.es)"
            echo "  -r, --reference NOMBRE    Nombre de la persona de referencia"
            echo "  --offline                 Modo offline (usar datos integrados)"
            echo "  --url URL                 URL específica a consultar"
            echo "  --help, -h                Mostrar esta ayuda"
            exit 0
            ;;
        *)
            echo "Argumento desconocido: $1"
            exit 1
            ;;
    esac
done

# Verificar requisitos
if ! command -v javac &> /dev/null; then
    echo "Error: javac no encontrado. Instala JDK 17+."
    exit 1
fi

if [ -z "$DOMAIN" ]; then
    echo "Error: Se requiere el dominio (-d/--domain)."
    exit 1
fi

# Compilar si es necesario
CLASS_FILE="$SCRIPT_DIR/BadajozAytoContactos.class"
if [ ! -f "$CLASS_FILE" ] || [ "$SCRIPT_DIR/BadajozAytoContactos.java" -nt "$CLASS_FILE" ]; then
    echo "Compilando BadajozAytoContactos.java..."
    javac "$SCRIPT_DIR/BadajozAytoContactos.java" -d "$SCRIPT_DIR"
    if [ $? -ne 0 ]; then
        echo "Error: Fallo en la compilación."
        exit 1
    fi
fi

# Construir argumentos Java
JAVA_ARGS=()
JAVA_ARGS+=("-d" "$DOMAIN")
JAVA_ARGS+=("-r" "$REFERENCE")

if [ "$OFFLINE" = true ]; then
    JAVA_ARGS+=("--offline")
fi

if [ -n "$URL_ARG" ]; then
    JAVA_ARGS+=("--url" "$URL_ARG")
fi

# Ejecutar
echo "=== Ejecutando BadajozAytoContactos ==="
java -cp "$SCRIPT_DIR" BadajozAytoContactos "${JAVA_ARGS[@]}"

# Mover resultados al directorio de salida si existen
if [ -f "$SCRIPT_DIR/badajoz_ayto_results.json" ]; then
    mv "$SCRIPT_DIR/badajoz_ayto_results.json" "$OUTPUT_DIR/"
    echo "Resultados guardados en: $OUTPUT_DIR/badajoz_ayto_results.json"
fi

if [ -f "$SCRIPT_DIR/badajoz_ayto_results.csv" ]; then
    mv "$SCRIPT_DIR/badajoz_ayto_results.csv" "$OUTPUT_DIR/"
    echo "Resultados CSV guardados en: $OUTPUT_DIR/badajoz_ayto_results.csv"
fi