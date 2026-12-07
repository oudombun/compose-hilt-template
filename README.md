# Compose Hilt Template

Single-module Android starter template using Kotlin, Jetpack Compose, and Hilt.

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

## Updates

**2026**
- Rebuilt original Groovy/XML Dagger-Hilt boilerplate into Kotlin DSL + Gradle Version Catalog
- Migrated from KAPT & XML Fragments to `KSP`, `Jetpack Compose`, `Material 3`, and `Jetpack Navigation 3`
- Upgraded to Kotlin `2.2.10`, AGP `8.13.2`, Hilt `2.57.2`, Room `2.8.5`, DataStore `1.3.0`, Retrofit `2.11.0`, and Target SDK `36`
- Removed tracked `.gradle/`, `.idea/`, and `local.properties` files

## License

Copyright 2026 Bun Monyoudom — licensed under the [Apache License 2.0](LICENSE).
