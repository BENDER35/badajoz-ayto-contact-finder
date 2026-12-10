@echo off
:: Script de publicación para Windows .NET
:: Publica la versión compilada de BadajozAytoContactos

setlocal enabledelayedexpansion

:: Directorios
set SCRIPT_DIR=%~dp0
set PROJECT_DIR=%~dp0..

:: Publicar la aplicación .NET
cd /d "%PROJECT_DIR%\windows-dotnet"

echo Publicando BadajozAytoContactos...
dotnet publish -c Release -r win-x64 --self-contained true -o ../publish

if %errorlevel% neq 0 (
    echo Error durante la publicación.
    pause
    exit /b %errorlevel%
)

echo.
echo === Publicación completada ===
echo.
echo Ubicación del ejecutable: %PROJECT_DIR%\publish\BadajozAytoContactos.exe
echo.
echo Uso:
echo   %PROJECT_DIR%\publish\BadajozAytoContactos.exe -d ayto-badajoz.es -r "Nombre Referencia"
echo.

pause