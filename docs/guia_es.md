# Guía didáctica (Español)

## 1. Objetivo
Esta guía explica cómo usar el script para **buscar datos de contacto públicos y personas de referencia del ayuntamiento de Badajoz** en las páginas oficiales y exportar los resultados a archivos JSON y CSV.

El proyecto incluye tres versiones:
- **Python (multiplataforma):** `badajoz_ayto_search.py`
- **Java (Linux/cross-platform):** `java-linux/`
- **.NET (Windows):** `windows-dotnet/`

## 2. Requisitos
### Python
- Python 3.6+
- theHarvester (opcional pero recomendado)

### Linux (Java)
- Java JDK 17 o superior (`java -version`, `javac -version`)
- Bash
- Acceso a internet (opcional si usas `--offline`)

### Windows (.NET)
- .NET SDK 8 o superior (`dotnet --version`)
- PowerShell o CMD
- Acceso a internet (opcional si usas `--offline`)

## 3. Cómo funciona (paso a paso)
1. **Recogida de páginas**: el script descarga páginas públicas oficiales del ayuntamiento de Badajoz (o usa modo offline).
2. **Limpieza del HTML**: elimina scripts/estilos y convierte el HTML a texto legible.
3. **Extracción**: busca patrones de:
   - Teléfonos (formato español `925 XXX XXX`)
   - Correos electrónicos (`mailto:` y texto)
   - Ubicaciones/sedes (líneas con palabras clave como Badajoz, Plaza, Calle, etc.)
   - Personas de referencia (nombres y cargos del organigrama público)
4. **Normalización y deduplicado**: unifica formatos y elimina duplicados.
5. **Exportación**: guarda los resultados en `output/` como JSON y CSV.

## 4. Ejecución en Python
```bash
python3 badajoz_ayto_search.py -d ayto-badajoz.es -r "Nombre Referencia"
```
O usar theHarvester:
```bash
python3 badajoz_ayto_search.py -d ayto-badajoz.es -r "Nombre Referencia" --method harvester
```

Modo offline (datos integrados):
```bash
python3 badajoz_ayto_search.py -d ayto-badajoz.es -r "Nombre Referencia" --no-harvester
```

Añadir URL concreta:
```bash
python3 badajoz_ayto_search.py -d ayto-badajoz.es -r "Nombre Referencia" --url https://ayto-badajoz.es/servicios
```

## 5. Ejecución en Linux (Java)
```bash
cd java-linux
./run.sh -d ayto-badajoz.es -r "Nombre Referencia"
```

Modo sin conexión (datos de referencia integrados):
```bash
./run.sh --offline -d ayto-badajoz.es -r "Nombre Referencia"
```

Añadir una URL concreta:
```bash
./run.sh --url https://ayto-badajoz.es/servicios -d ayto-badajoz.es -r "Nombre Referencia"
```

## 6. Ejecución en Windows (.NET)
```bat
cd windows-dotnet
dotnet run --project BadajozAytoContactos.csproj -d ayto-badajoz.es -r "Nombre Referencia"
```

Modo sin conexión:
```bat
dotnet run --project BadajozAytoContactos.csproj -- --offline -d ayto-badajoz.es -r "Nombre Referencia"
```

Generar ejecutable/publicación para Windows:
```bat
publish-windows.bat
```

## 7. Salida generada
- `badajoz_ayto_results.json`: estructura completa (fuentes, contactos, personas, avisos).
- `badajoz_ayto_results.csv`: tabla de contactos (tipo, valor, fuente, contexto).

## 8. Buenas prácticas y límites
- Usa solo información **pública** y respeta la normativa de protección de datos y las condiciones del sitio.
- Verifica los datos antes de usarlos comercialmente.
- La estructura web del ayuntamiento puede cambiar; si falla la extracción, revisa los patrones o usa `--offline`.
- El script incluye un conjunto mínimo de datos de referencia públicos para que siempre devuelva un resultado útil.

## 9. Resolución de problemas
- **`python` no encontrado**: instala Python 3.6+ y asegúrate de que está en el PATH.
- **`javac`/`java` no encontrado**: instala JDK y revisa el `PATH`.
- **`dotnet` no encontrado**: instala .NET SDK.
- **Sin resultados de email**: algunas webs ocultan emails; revisa el JSON/CSV de teléfonos y ubicaciones o usa las fuentes oficiales mostradas.
- **Error de red**: prueba `--offline` o revisa proxy/firewall.