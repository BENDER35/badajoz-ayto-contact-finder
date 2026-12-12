@echo off
rem Lanzador Windows para Badajoz Ayuntamiento Contact Search Tool (delega en el .ps1 de esta carpeta)
setlocal
powershell -ExecutionPolicy Bypass -File "%~dp0badajoz-ayto-contact-finder.ps1" %*
exit /b %ERRORLEVEL%
