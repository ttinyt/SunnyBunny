# Generelt

Alle diagrammer er skrevet med PlantUML. Det er videre blitt generert SVG-filer av samtlige diagrammer. All kode for diagrammene samt genererte SVG-filer ligger i "team-22/diagrammer/", som videre i filen betegnes som "path".

## Diagrammer som befinner seg i "path/Class_diagram/"

- **class_diagram.svg**: Fullstendig klassediagram for hele applikasjonen.
- **class_diagram_simplified.svg**: Forenklet versjon av klassediagrammet.

Disse diagrammene er inkludert for å gi et fullstendig bilde over applikasjonen. Den simplifiserte versjon tillater raskere innsetting i applikasjonen enn den fullstendige. Dog er begge viktige for å vise detaljer.
Slik vist i vårt klassediagram følger vår applikasjon strengt MVVM-modellen.

## Diagrammer som befinner seg i "path/API_diagrams/"

- **api_overview.svg**: En forenklet oversikt av bare API (DataSources + Repositories).
- **frost_API_sequence_diagram.svg**: Diagram som viser vår implementasjon av Frost API.
- **MVP_data_flow.svg**: Diagram som viser data-flyt i vår MVP.

> **Merk:** Diagram for Frost-API befinner seg i "path/API_diagrams".

## Diagrammer som befinner seg i "path/Usecase_diagrams/"

Disse diagrammene tilhører use cases, og visualiserer hvordan brukeren skal interagere med applikasjonen. De er inkludert for å visualisere valg som kan tas, og følger av disse. Se nedenfor.

---

Nedenfor er tekstlig beskrivelse av de viktigste use-casene.

# Use Case 1: Mulighet for Strømproduksjon på Taket til Hytta

1. **Introduksjon:**  
   Brukeren initierer appen og blir presentert med introduksjonsskjermen som beskriver appens funksjonalitet. Etter dette navigeres brukeren til et interaktivt kart.

2. **Aktivitet på interaktivt kart:**  
   Brukeren søker etter hyttas adresse ved å bruke søkefeltet øverst på skjermen. Appen foreslår adresser i sanntid basert på det som blir skrevet inn, og brukeren velger den riktige adressen fra forslagene.

3. **Posisjonsbekreftelse:**  
   Etter å ha valgt adresse får brukeren opp et vindu for å bekrefte valget. Ved å trykke på bekreftelsesknappen blir brukeren tatt til neste skjerm for innsetting av takinformasjon.

4. **Innsetting av takinformasjon:**  
   Brukeren fører inn navnet på taket til hytta, takareal, takvinkel og himmelretning. Arealet kan tegnes i kartet ved å trykke på "Tegn i kart"-knapp som gir tilgang til et satellitt-kart zoomet inn på hyttas tak.

5. **Bekreftelse og beregning:**  
   Brukeren trykker på “(+) Takflate”-knappen for å legge til takflaten til hyttas tomt. Deretter trykker brukeren på "Beregn"-knappen. Appen utfører nødvendige beregninger basert på posisjon, tid, værdata og strømpriser.

6. **Resultater:**  
   Brukeren får en detaljert oversikt over estimert produsert strøm og potensielle besparelser ved å installere solcellepanel på hyttas tak. Brukeren lagrer hyttas tomt som favoritt og får bekreftelse om dette.

Use case diagram for denne er "add_roof_and_show_results.svg".

Aktivitetsdiagram for denne use casen er "path/Main_flow/add_roof_activity_diagram.svg".

Sekvensdiagram for denne use casen er "path/Main_flow/add_roof_sequence_diagram.svg".

---

# Use Case 2: Glemte å Legge til et Tak, Korrigerer Dette i Favoritter-siden

1. **Tilgang til favoritter:**  
   Brukeren navigerer til "Favoritter"-ikonet i navigasjonslinjen etter å ha innsett at et tak på hytta mangler i beregningen.

2. **Redigering av favoritter:**  
   Brukeren ser en oversikt over lagrede favoritter i en "Dropdown-Menu". Den valgte hyttas favoritt blir trykket på.

3. **Legge til nytt tak:**  
   Brukeren trykker på "Rediger" for å endre den lagrede informasjonen. Her velger brukeren å “Legge til ny takflate” og blir ledet tilbake til skjermen for innsetting av takinformasjon.

4. **Oppdatering av takinformasjon:**  
   Brukeren skriver inn navnet, arealet, vinkelen og himmelretningen for det nye taket ved hjelp av funksjonalitetene beskrevet tidligere, inkludert muligheten for å tegne området på satellitt-kart.

5. **Bekreftelse og lagring:**  
   Brukeren trykker på “(+) Takflate”-knappen og får tilbakemelding om at takflaten er lagt til. Brukeren har nå mulighet til å utføre nye beregninger på hyttas tomt.

6. **Gjennomgang av endringer:**  
   Brukeren går gjennom resultatene og lagrer hytta igjen som favoritt med oppdatert takinformasjon. Brukeren kan også se morsomme oversikter over hva produsert strøm kan brukes til, basert på det oppdaterte resultatet.

Use case diagram for denne ligger i "path/Usecase_diagrams/change_favorite.svg"

# Use Case 3: Bruker som har lyst til å lære mer om solceller og strømstøtte

1. **Navigasjon til informasjonsside:**  
   Brukeren åpner applikasjonen og trykker på "Info-ikonet" i navigasjonslinjen for å gå til informasjonssiden.

2. **Utforske strømstøtte:**  
   På informasjonssiden finner brukeren seksjonen "Strømstøtte", som beskriver hvordan Enova-tilskuddet fungerer. Brukeren leser teksten og føler seg tilfreds med den informasjonen som er tilgjengelig uten å klikke på hyperlinken.

3. **Lære om solceller:**  
   Brukeren navigerer videre til seksjonen "Solceller" på informasjonssiden. Her tilbys en dyptgående forklaring på hvordan solceller fungerer som energikilde og annen relevant informasjon om teknologien.

4. **Ekstra informasjonsressurser:**  
   Brukeren kan også besøke seksjonene "Utregningen" for å forstå hvordan appen beregner strømproduksjon og besparelser, samt "Om oss" for å lære mer om utviklingsteamet bak applikasjonen.

5. **Vanlig innstilling:**  
   Brukeren har mulighet til å se introduksjonen av appen på nytt hvis ønskelig. Dette kan gi bedre forståelse av appens funksjoner.

6. **Test av innstilling:**  
   Brukeren prøver "Dark Mode" funksjonen for å se hvordan applikasjonen ser ut i mørk modus kontra lys modus. Preferansen blir lagret, og brukeren kan switch mellom de to visningene avhengig av behov.

7. **Konklusjon:**  
   Brukeren føler seg nå bedre informert både om solceller og strømstøtteordninger, og hvordan appen fungerer generelt.