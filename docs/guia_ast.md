# Guía didáutica (Bable / Asturianu)

## 1. Oxetivu
Esta guía esplica cómo usar el script pa **alcontrar datos de contautu públicos y persones de referencia del ayuntamentu de Badajoz** nes páxines oficials y esportar los resultaos a ficheros JSON y CSV.

El proyeutu inclúi dues versions:
- **Python (multiplataforma):** `badajoz_ayto_search.py`
- **Java (Linux/multiplataforma):** `java-linux/`
- **.NET (Windows):** `windows-dotnet/`

## 2. Requisitos
### Python
- Python 3.6+
- theHarvester (opcional hauzbeteko)

### Linux (Java)
- Java JDK 17 o superior (`java -version`, `javac -version`)
- Bash
- Accesu a internet (opcional si uses `--offline`)

### Windows (.NET)
- .NET SDK 8 o superior (`dotnet --version`)
- PowerShell o CMD
- Accesu a internet (opcional si uses `--offline`)

## 3. Cómo funciona (pasu a pasu)
1. **Recoyida de páxines**: descarga páxines públiques del ayuntamentu de Badajoz (o usa mou ensin conexón).
2. **Llimpieza del HTML**: quita scripts/estilos y convierte'l HTML en testu llexible.
3. **Estraición**: busca patrones de:
   - Teléfonos (formatu español `925 XXX XXX`)
   - Correos electrónicos (`mailto:` y testu)
   - Allugamientos/sedes (pallabres clave: Badajoz, Plaza, Calle, etc.)
   - Persones de referencia (nomes y cargos del organigrama públicu)
4. **Normalización y desduplicación**: unifica formatos y quita duplicaos.
5. **Esportación**: guarda los resultaos en `output/` como JSON y CSV.

## 4. Execución en Python
```bash
python3 badajoz_ayto_search.py -d ayto-badajoz.es -r "Nome Referencia"
```
Usando theHarvester:
```bash
python3 badajoz_ayto_search.py -d ayto-badajoz.es -r "Nome Referencia" --method harvester
```

Modo ensin conexón (datos de referencia integraos):
```bash
python3 badajoz_ayto_search.py -d ayto-badajoz.es -r "Nome Referencia" --no-harvester
```

Amestar una URL concreta:
```bash
python3 badajoz_ayto_search.py -d ayto-badajoz.es -r "Nome Referencia" --url https://ayto-badajoz.es/servicios
```

## 5. Execución en Windows (.NET)
```bat
cd windows-dotnet
dotnet run --project BadajozAytoContactos.csproj -d ayto-badajoz.es -r "Nome Referencia"
```

Modo ensin conexón:
```bat
dotnet run --project BadajozAytoContactos.csproj -- --offline -d ayto-badajoz.es -r "Nome Referencia"
```

Publicar versión pa Windows:
```bat
publish-windows.bat
```

## 6. Ficheros de salida
- `badajoz_ayto_results.json`: estructura completa (fontes, contautos, personas, avisos).
- `badajoz_ayto_results.csv`: tabla de contautos (tipu, valor, fonte, contestu).

## 7. Bones práutiques nìgles
- Usa namái información **pública** y respeta la normativa de protección de datos y les condiciones del sitiu.
- Verifica los datos enantes d'usalos.
- La estructura web del ayuntamentu puede camudar; si falla la estraición, axusta los patrones o usa `--offline`.
- El script inclúi un conxuntu mínimu de datos públics de referencia pa devolver sempre un resultáu útil.

## 8. Solución de problemes
- **`python` nun s'atopa**: instala Python 3.6+ y egiaztatu PATH.
- **`javac`/`java` nun s'atopa**: instala JDK y revisa'l PATH.
- **`dotnet` nun s'atopa**: instala .NET SDK.
- **Nun apaecen correos**: dalgunes webs escuenden correos; mira teléfonos/allugamientos o les fontes oficiales.
- **Fallu de rede**: prueba `--offline` o revisa proxy/firewall-a.