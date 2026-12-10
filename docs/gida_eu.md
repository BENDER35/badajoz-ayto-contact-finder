# Gida didaktikoa (Euskara)

## 1. Helburua
Gida hori deskribatzen du nola erabili scripta **Buscador de datos de kontaktu eta erreferentziazko pertsonen ayuntamentu de Badajoz** orrialde ofizialetatik bilatzeko, eta emaitzak JSON eta CSV fitxategietara esportatzeko.

Proiektuak hiru bertsio ditu:
- **Python (multiplataforma):** `badajoz_ayto_search.py`
- **Java (Linux/plataforma anitzekoa):** `java-linux/`
- **.NET (Windows):** `windows-dotnet/`

## 2. Baldintzak
### Python
- Python 3.6+
- theHarvester (opcional hauzbeteko)

### Linux (Java)
- Java JDK 17 edo berriagoa (`java -version`, `javac -version`)
- Bash
- Internet sarbidea (aukerakoa `--offline` erabilera)

### Windows (.NET)
- .NET SDK 8 edo berriagoa (`dotnet --version`)
- PowerShell edo CMD
- Internet sarbidea (aukerakoa `--offline` erabilera)

## 3. Nola funtzionatzen duen (urratsez urrats)
1. **Orrien bilketa**: Nahiko ofizialiko publikako paginaak deskargatzen ditu (edo lineaz kanpoko modua erabiltzen du).
2. **HTML garbiketa**: Scripta softwareak/estiloak kendu eta HTMLa testu irakurgarri bihurtzen du.
3. **Erauzi**: honako patroi hauek bilatzen ditu:
   - Telefonak (Espainiako formatoa `925 XXX XXX`)
   - Posta elektronikoak (`mailto:` eta testu edozerra)
   - Kokapenak/egoitzak (gako-hitzak: Badajoz, Plaza, Calle, etab.)
   - iaketazko pertsonen izenak eta karguak
4. **Normalizazioa eta bikoiztuak kentzea**: formatuak bateratu eta bikoiztuak ezabatz daitezke.
5. **Esportazioa**: emaitzak `output/` karpetan JSON eta CSV formatuan gordetzen ditu.

## 4. Linux-ean exekutatu (Java)
```bash
cd java-linux
./run.sh -d ayto-badajoz.es -r "Izena"
```

Lineaz kanpoko modua (barneko erreferentzia-datuak):
```bash
./run.sh --offline -d ayto-badajoz.es -r "Izena"
```

URL zehatz bat gehitu:
```bash
./run.sh --url https://ayto-badajoz.es/servicios -d ayto-badajoz.es -r "Izena"
```

## 5. Windowsen exekutatu (.NET)
```bat
cd windows-dotnet
dotnet run --project BadajozAytoContactos.csproj -d ayto-badajoz.es -r "Izena"
```

Lineaz kanpoko modua:
```bat
dotnet run --project BadajozAytoContactos.csproj -- --offline -d ayto-badajoz.es -r "Izena"
```

Windows-erako bertsioa publishatu:
```bat
publish-windows.bat
```

## 6. Sortutako irteerak
- `badajoz_ayto_results.json`: egitura osoa (iturriak, kontaktuak, personas abisuak).
- `badajoz_ayto_results.csv`: kontaktuen taula (mota, balioa, iturria, testuingurua).

## 7. Praktika onak eta mugak
- Erabili soilik informazio **publikoa** eta errespetatu datuen babesaren arauak eta webgunearen baldintzak.
- Egiaztatu datuak erabili aurretik.
- Ayuntamentu Badeko web-egitura aldatu daiteke; ifaluazea ezabatzeko, patroiak aldatu edo `--offline` erabili.
- Scriptaknoriko datu publiko minimoak ditu, beti emaitza erabilgarria emateko.

## 8. Arazoen konponketa
- **`python` ez da aukeratu**: Python 3.6+ instalatu eta PATH-ean egiaztatu.
- **`javac`/`java` ez da aukeratu**: JDK instalatu eta PATH-an egiaztatu.
- **`dotnet` ez da aukeratu**: .NET SDK instalatu.
- **Ez da emailik aurkitu**: webgune batzuek emailak ezkutatzen dituzte; begiratu telefonoak/kokapenak edo iturri ofizialak shownik.
- **Sare-errorea**: `--offline` probatu edo proxy/firewall-a egiaztatu.