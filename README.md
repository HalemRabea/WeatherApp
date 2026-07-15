# WeatherApp

An Android project built with a **composite `build-logic` build using custom convention plugins**,
strict **Clean Architecture** (`domain` → `data` → `presentation`, dependency direction always
inward), and the **"`:app` is the composition root"** Hilt rule where feature modules only
declare interfaces.

The app is **100% Jetpack Compose**, no Fragments/ViewBinding, type-safe Navigation Compose
routes, and Kotlin Coroutines/Flow (`StateFlow`) instead of LiveData.

Weather data comes from **[Open-Meteo](https://open-meteo.com)** — free, no API key required,
so there's nothing to configure before running the app.

## Module graph

```
WeatherApp/
├── build-logic/convention/          composite build: weatherapp.android.application,
│                                     weatherapp.android.library, weatherapp.jvm.library,
│                                     weatherapp.domain, weatherapp.data, weatherapp.presentation,
│                                     weatherapp.hilt
├── app/                             composition root — DI bindings, NavHost, theming only
├── core/
│   ├── model/                       plain-Kotlin shared entities (CurrentWeather, Forecast, City...)
│   ├── common/                      ApiState/ApiError, ErrorHandler, executeApi (StateFlow-based)
│   ├── designsystem/                Compose theme + shared Loading/Error composables
│   └── network/                     shared Retrofit/OkHttp/Json wiring, two named Retrofit
│                                     instances (@ForecastApi, @GeocodingApi) — no API key needed
└── features/
    ├── currentweather/{domain,data,presentation}
    ├── forecast/{domain,data,presentation}
    └── citysearch/{domain,data,presentation}
```

Every feature follows the same three-module template:

| Layer | Plugin | Depends on | Contains |
|---|---|---|---|
| `domain` | `weatherapp.domain` | `:core:model` | entities (reused from `:core:model`), repository *interfaces*, use cases |
| `data` | `weatherapp.data` | sibling `domain`, `:core:network` | Retrofit service, DTOs, `toEntity()` mappers, `XxxRepositoryImpl` |
| `presentation` | `weatherapp.presentation` | sibling `domain`, `:core:designsystem`, `:core:common` | `@HiltViewModel`, Compose screen (`XxxRoute` composable — the Compose equivalent of a Fragment) |

`domain` never depends on `data` or `presentation`. `:app` is the only module that depends on all
three layers of every feature, and owns:
- `di/FeatureXxxModule.kt` — binds each repository interface to its impl (composition-root rule)
- `navigation/Destinations.kt` — `@Serializable` type-safe Navigation Compose routes
- `ui/WeatherApp.kt` — the root `NavHost`

## Flow

`CitySearchDestination` (start) → search a city via Open-Meteo's geocoding API → tap a result →
`WeatherDetailDestination(cityName, country, lat, lon)` → tabs for **Current** weather and
**7-Day Forecast**, each backed by its own feature module and `ApiState` (Loading/Success/Failure
with retry).

## Localization

`values/strings.xml` + `values-ar/strings.xml` are set up from day one in `:app`, to avoid
retrofitting localization later.

## Building

Requires Android Studio (Ladybird/Koala+) with JDK 17. Open the project root and sync — Gradle
will pick up `build-logic` automatically via `pluginManagement { includeBuild("build-logic") }`
in `settings.gradle.kts`. No `local.properties` API keys are required since Open-Meteo is key-free.

## Extending

To add a new feature (e.g. "settings" or "hourly forecast"):
1. `features/<name>/{domain,data,presentation}` — three modules, one `build.gradle.kts` each
   (usually ~10 lines, just the convention plugin + `project(...)` deps)
2. Add all three to `settings.gradle.kts`
3. `app/di/Feature<Name>Module.kt` — bind repository + provide Retrofit service
4. `app/navigation/Destinations.kt` — add a `@Serializable` route
5. Wire the route into `app/ui/WeatherApp.kt`'s `NavHost`
