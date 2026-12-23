# Periodic Table Reference

A Kotlin Android reference app that loads periodic-element records from a bundled JSON asset and presents them in a responsive grid.

## Features

- 119 bundled element records sorted by atomic number
- Atomic number, name, period, atomic mass, density, and phase
- Two-column portrait and four-column landscape layouts
- Detail view for the selected element
- Embedded French Wikipedia page
- External-browser and periodic-table menu links
- Android 7.0+ support (`minSdk 24`)

## Screenshots

![Periodic element grid](docs/screenshots/periodic-grid.png)

![Element detail and Wikipedia](docs/screenshots/periodic-detail.png)

## Technology

- Kotlin
- Android Views and `GridView`
- `BaseAdapter`
- JSON assets
- Android WebView
- AndroidX and Material Components

## Data and network use

Element data is bundled with the app in `app/src/main/assets/elements.json`. Internet access is required only to display the linked Wikipedia pages.

The data is the supplied academic dataset and includes 119 records.

## Run

Open the project in Android Studio, sync Gradle, and run the `app` configuration.

```bash
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

On Windows, use `gradlew.bat` instead.

## Manual verification checklist

- Open the grid in portrait and landscape and select an element.
- Verify that all six data fields render in the detail view.
- Test the external browser link and WebView online; confirm that the bundled grid still works without a network.

## Présentation française

Application Android de consultation de données JSON, avec grille adaptative et navigation vers les détails. Les données livrées sont celles de l’archive du projet.

## Portfolio professionnel / Developer portfolio

[Case studies · Études de cas](https://khaled-abidi-tech.github.io/#projects)
