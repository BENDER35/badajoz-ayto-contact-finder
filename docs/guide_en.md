# Didactic Guide (English)

## 1. Goal
This guide explains how to use the script to **find public contact data and reference persons of the Badajoz city council** from official pages and export the results to JSON and CSV files.

The project includes three versions:
- **Python (cross-platform):** `badajoz_ayto_search.py`
- **Java (Linux/cross-platform):** `java-linux/`
- **.NET (Windows):** `windows-dotnet/`

## 2. Requirements
### Python
- Python 3.6+
- theHarvester (optional but recommended)

### Linux (Java)
- Java JDK 17+ (`java -version`, `javac -version`)
- Bash
- Internet access (optional if you use `--offline`)

### Windows (.NET)
- .NET SDK 8+ (`dotnet --version`)
- PowerShell or CMD
- Internet access (optional if you use `--offline`)

## 3. How it works (step by step)
1. **Page collection**: downloads official public Badajoz city council pages (or uses offline mode).
2. **HTML cleanup**: removes scripts/styles and converts HTML to readable text.
3. **Extraction**: finds patterns for:
   - Phone numbers (Spanish `925 XXX XXX` format)
   - Emails (`mailto:` and plain text)
   - Locations/offices (keyword-based lines such as Badajoz, Plaza, Calle, etc.)
   - Reference people (names and roles from the public organigram)
4. **Normalization & deduplication**: unifies formats and removes duplicates.
5. **Export**: writes results to `output/` as JSON and CSV.

## 4. Run on Python
```bash
python3 badajoz_ayto_search.py -d ayto-badajoz.es -r "Reference Name"
```
Using theHarvester:
```bash
python3 badajoz_ayto_search.py -d ayto-badajoz.es -r "Reference Name" --method harvester
```

Offline mode (built-in reference data):
```bash
python3 badajoz_ayto_search.py -d ayto-badajoz.es -r "Reference Name" --no-harvester
```

Add a specific URL:
```bash
python3 badajoz_ayto_search.py -d ayto-badajoz.es -r "Reference Name" --url https://ayto-badajoz.es/servicios
```

## 5. Run on Linux (Java)
```bash
cd java-linux
./run.sh -d ayto-badajoz.es -r "Reference Name"
```

Offline mode (built-in reference data):
```bash
./run.sh --offline -d ayto-badajoz.es -r "Reference Name"
```

Add a specific URL:
```bash
./run.sh --url https://ayto-badajoz.es/servicios -d ayto-badajoz.es -r "Reference Name"
```

## 6. Run on Windows (.NET)
```bat
cd windows-dotnet
dotnet run --project BadajozAytoContactos.csproj -d ayto-badajoz.es -r "Reference Name"
```

Offline mode:
```bat
dotnet run --project BadajozAytoContactos.csproj -- --offline -d ayto-badajoz.es -r "Reference Name"
```

Publish a Windows build:
```bat
publish-windows.bat
```

## 7. Output files
- `badajoz_ayto_results.json`: full structure (sources, contacts, people, warnings).
- `badajoz_ayto_results.csv`: contact table (type, value, source, context).

## 8. Good practices and limits
- Use only **public** information and respect data-protection rules and site terms.
- Verify data before commercial use.
- The Badajoz city council website structure may change; if extraction fails, adjust patterns or use `--offline`.
- The script includes a small built-in public baseline so it always returns a useful result.

## 9. Troubleshooting
- **`python` not found**: install Python 3.6+ and check PATH.
- **`javac`/`java` not found**: install a JDK and check PATH.
- **`dotnet` not found**: install the .NET SDK.
- **No emails found**: some sites hide emails; check phones/locations in the outputs or the official source pages.
- **Network error**: try `--offline` or check proxy/firewall.