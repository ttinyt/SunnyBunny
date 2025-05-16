# Arkitekturdokumentasjon

## Hensikt

Dette dokumentet er tiltenkt utviklere som skal videreutvikle applikasjonen, enten gjennom utvikling av nye funksjoner eller vedlikehold av den eksisterende løsningen. Det gir en overordnet introduksjon til arkitekturen og prinsippene som er benyttet for å sikre konsistens i kodestil, praksis og arkitektoniske avgjørelser.

## Oversikt

Vår applikasjon er designet for å hjelpe brukere med å beregne potensielle besparelser ved installasjon av solcellepaneler. Applikasjonsarkitekturen er organisert ved bruk av Model-View-ViewModel (MVVM) designmønster, som sikrer en klar separasjon mellom forretningslogikk og brukergrensesnitt.

### Data-lag

- **DataSources**: API-integrasjoner implementeres her for å hente nødvendig data til appen.
- **Repositories**: Tjener som leverer data fra DataSources til MasterRepository.
- **MasterRepository**: Fungerer som det eneste tilgangspunktet for datainnhenting fra API, og gir konsoliderte data fra alle repositories.

### ViewModel-lag

- **ViewModels**: Grensesnitt mellom datalaget (MasterRepository) og brukergrensesnittet. ViewModels holder states som brukes av skjermene i applikasjonen.

### UI-lag

- **Jetpack Compose**: Brukes til å lage brukergrensesnitt, ved å ta utgangspunkt i Material 3 designkomponenter for å sikre et moderne og helhetlig utseende.

## Brukte Teknologier

- **Kotlin**: Hele applikasjonen er skrevet i Kotlin.
- **Jetpack Compose**: For å bygge brukergrensesnittet, ved å bruke Material 3 for en konsekvent designopplevelse.
- **Room**: For lokal datalagring i applikasjonen, og gir en robust løsning for lokal databasehåndtering.
- **Ktor**: For å håndtere API-kall, og gir en fleksibel og kraftfull løsning for nettverkskommunikasjon.
- **Google Maps SDK**: For interaktivt kart.
- **Timber**: For logging.
- **Lottie**: For animasjoner.
- **Hilt & Dagger**: For dependency injection. Håndterer avhengigheter og forenkler objektoppretting og injeksjon i hele applikasjonen.
- **JUnit**: Rammeverk brukt for enhetstesting for å sikre funksjonalitet og systemets pålitelighet.
- **DataStore**: For å lagre brukerpreferanser, som for eksempel dark mode-innstillingen.
- **PlantUML**: For å lage diagrammer (Klasse-/Sekvens-/Aktivitets- og UseCase-diagrammer).

## Designvurderinger

Vi har sikret at viktige objektorienterte prinsipper er ivaretatt:
- **Lav kobling**: Komponentene samhandler minimalt med hverandre, noe som reduserer avhengigheter og potensielle påvirkninger ved endringer.
- **Høy kohesjon**: Hver komponent og klasse har et spesifikt formål, noe som gjør det enklere å vedlikeholde og utvide applikasjonen.
- **Design Patterns**: MVVM og ensrettet dataflyt (UDF) mønstre veileder strukturen og informasjonsflyten gjennom hele applikasjonen, hvilket resulterer i organisert, testbar og vedlikeholdbar kode.

## Testframgangsmåte og Feilhåndtering

- Vi har stort sett fulgt testdrevet utvikling (TDD), spesielt for API-kall. Dette innebærer at tester ble skrevet før selve koden, noe som sikrer god kvalitet og funksjonalitet.
- For UI har vi dessverre ingen enhetstester, noe som er en svakhet.
- Ved feil med API-kall benyttes gjennomsnittlige verdier for utregningen, hvilket gir en stabil og brukervennlig applikasjonsopplevelse.

## Skalerbarhet

- Projektet er enkelt å skalere opp. Å legge til nye API-kilder i DataSources og å utvide med nye ViewModels er enkelt på grunn av strukturen med MasterRepository. Hilt håndterer endring av dependencies på en enkel måte, hvilket muliggjør effektiv videreutvikling.

## API-nivå

Applikasjonen er rettet mot Android API-nivå 24 og oppover. Dette nivået er valgt for å sikre en god blanding mellom tilgang på moderne funksjonalitet og å nå ut til flest mulige brukere.
