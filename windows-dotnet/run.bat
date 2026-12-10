@echo off
:: Script de ejecución para la versión .NET (Windows)
:: Badajoz Ayuntamiento Contact Search

setlocal enabledelayedexpansion

:: Directorios
set SCRIPT_DIR=%~dp0
set PROJECT_DIR=%~dp0..
set OUTPUT_DIR=%PROJECT_DIR%\output

:: Cre directorio de salida si no existe
if not exist "%OUTPUT_DIR%" mkdir "%OUTPUT_DIR%"

:: Parsear argumentos
set DOMAIN=""
set REFERENCE=""

:parse_loop
if "%~1"=="" goto end_parse

if "%~1"=="-d" or "%~1"=="--domain" (
    set DOMAIN=%~2
    shift 2
    goto parse_loop
)

if "%~1"=="-r" or "%~1"=="--reference" (
    set REFERENCE=%~2
    shift 2
    goto parse_loop
)

shift
goto parse_loop

:end_parse

:: Verificar argumentos requeridos
if "%DOMAIN%"=="" (
    echo Error: Se requiere el dominio (-d/--domain)
    echo Uso: BadajozAytoContactos.bat -d ayto-badajoz.es -r "Nombre Referencia"
    pause
    exit /b 1
)

echo.
echo === Badajoz Ayuntamiento Contact Search ===
echo Dominio: %DOMAIN%
echo Persona de referencia: %REFERENCE%
echo.

:: Ejecutar la aplicación .NET
cd /d "%PROJECT_DIR%"
dotnet run --project windows-dotnet -- "%DOMAIN%" "%REFERENCE%"

:: Mover resultados si existen
if exist badajoz_ayto_results.json (
    move badajoz_ayto_results.json "%OUTPUT_DIR%\"
    echo Resultados guardados en: %OUTPUT_DIR%\badajoz_ayto_results.json
)

if exist badajoz_ayto_results.csv (
    move badajoz_ayto_results.csv "%OUTPUT_DIR%\"
    echo Resultados CSV guardados en: %OUTPUT_DIR%\badajoz_ayto_results.csv
)

echo.
echo === Fin de la búsqueda ===