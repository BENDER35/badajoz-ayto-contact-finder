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
