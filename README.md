# Badajoz Ayuntamiento Contact Search Tool

## Overview
Script to search for contact data and reference persons of the Badajoz city council (Ayuntamiento de Badajoz). Available in three versions:
- Python (cross-platform)
- .NET (Windows)
- Java (Linux)

## Features
- Search contact information using web scraping
- Extract email addresses and phone numbers
- Extract physical addresses
- Search for reference persons
- Multi-language support (Spanish, English, Basque, Asturian)
- Results saved in JSON and CSV format
- Integration with theHarvester for domain searching

## Versions

### Python Version (Cross-platform)
```bash
python3 badajoz_ayto_search.py -d ayto-badajoz.es -r "Nombre Referencia"
```

### .NET Version (Windows)
```bash
cd windows-dotnet
dotnet run --project BadajozAytoContactos.csproj -d ayto-badajoz.es -r "Nombre Referencia"
```
Or run the compiled executable from the `publish` directory.

### Java Version (Linux)
```bash
cd java-linux
./run.sh -d ayto-badajoz.es -r "Nombre Referencia"
```

## Output
Results are saved as `badajoz_ayto_results_YYYYMMDD_HHMMSS.{json,csv}` containing:
- Timestamp and search date
- Domain searched
- Reference person
- Email addresses found
- Phone numbers found
- Physical addresses found
- Source of search (theHarvester or fallback pattern matching)

## Prerequisites

### Python
- Python 3.6+
- theHarvester tool (optional, for enhanced searching)
- `pip install theHarvester`

### .NET
- .NET 8.0 SDK
- HtmlAgilityPack package

### Java
- JDK 17 or superior
- Java 17+ installed

## License
MIT License# Test mirror

<!-- PLATAFORMAS:INICIO -->
## Plataformas: Windows · Android (APK) · Termux y espejo GitHub <-> GitLab

| Plataforma | Versión en este repo | Uso |
|---|---|---|
| Linux | Programa principal del repo (`badajoz_ayto_search.py`) | Ejecuta el programa como indica el README principal |
| Windows | `windows/badajoz-ayto-contact-finder.cmd` / `windows/badajoz-ayto-contact-finder.ps1`, o el proyecto .NET: `windows-dotnet/BadajozAytoContactos.csproj` | `powershell -ExecutionPolicy Bypass -File windows\badajoz-ayto-contact-finder.ps1 --list` · `windows\badajoz-ayto-contact-finder.cmd` |
| Android (APK) | `android/badajoz-ayto-contact-finder.apk` (WebView + puente a Termux) | Instala el APK y pulsa «Ejecutar en Termux» (requiere Termux de F-Droid) |
| Termux | `termux/badajoz-ayto-contact-finder.sh` | `bash termux/badajoz-ayto-contact-finder.sh --install` · `bash termux/badajoz-ayto-contact-finder.sh --list` · `bash termux/badajoz-ayto-contact-finder.sh --run 1` |

- **Espejo bidireccional automático:** GitHub: https://github.com/BENDER35/badajoz-ayto-contact-finder · GitLab: https://gitlab.com/BENDER_5000/badajoz-ayto-contact-finder
- GitLab → GitHub: *push mirror* nativo de GitLab (Settings → Repository → Mirroring) + respaldo `mirror-pull-gitlab.yml`.
- GitHub → GitLab: workflow `mirror-to-gitlab.yml` + `scripts/mirror.sh --to gitlab` (sin `--force`; si diverge, avisa).
- Verificar sin escribir: `bash scripts/mirror.sh --to gitlab --verify` y `bash scripts/mirror.sh --to github --verify`.
- Detalle completo y comandos de compilación: [`PLATAFORMAS.md`](PLATAFORMAS.md).
<!-- PLATAFORMAS:FIN -->

---

## Versión para Linux de bajos recursos / equipos antiguos (release aparte)

Se publica una release separada **`v2026.12.20-lowres`** pensada para equipos con pocos recursos o hardware antiguo.

### Artefactos (según el proyecto)
- `*-linux-portable.zip` / `.tar.gz`: paquete portable para Linux (scripts/JAR/binarios incluidos cuando aplica).
- `*_all.deb` / `*_amd64.deb`: paquete Debian/Ubuntu.
- `*-windows-x64.zip`: ejecutable/paquete para Windows x64 (cuando aplica).
- `*-linux-x64.zip`, `*-linux-arm64.zip`, `*-linux-armhf.zip`: binarios Linux (cuando aplica).
- `*.jar`: ejecutable Java (requiere JRE 8+), opción ligera para equipos antiguos.

### Recomendaciones para equipos antiguos / bajos recursos
- Preferir el binario/script/ JAR más simple (menor RAM/CPU).
- En Linux usar `.deb` o el paquete portable `.tar.gz`.
- Evitar modos con historial completo o ejecución paralela masiva; usar opciones de límite cuando existan.
- No requiere GPU ni servicios en segundo plano.
