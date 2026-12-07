# Android Starter (Hilt)

Single-module Android starter template using Kotlin, Jetpack Compose, and Hilt.

Originally created as a Groovy/XML Dagger-Hilt boilerplate — rebuilt in 2026 with Kotlin DSL, Version Catalog, KSP, Jetpack Compose, and Navigation 3.

## Included

- `Jetpack Compose` + Material 3
- `Jetpack Navigation 3` with type-safe `@Serializable` routes
- `Hilt` DI with `KSP` (no KAPT)
- `Room DB` + typed `Jetpack DataStore` (Kotlinx Serialization)
- `Retrofit`, `OkHttp`, and `Kotlinx Serialization` converter
- `Coroutines` + `StateFlow` + `AppResult` helper
- Kotlin 2.2, Gradle Version Catalog, Target SDK 36

## Project Structure

```text
com.oudombun.starter/
├── core/
│   ├── common/
│   ├── network/
│   ├── database/
│   ├── datastore/
│   ├── data/
│   └── designsystem/
├── navigation/
└── feature/
    ├── home/
    └── detail/
```

## License

Copyright 2026 Bun Monyoudom — licensed under the [Apache License 2.0](LICENSE).
