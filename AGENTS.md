# Repository Guidelines

## Project Structure & Module Organization

This is a Kotlin Multiplatform project for Android, iOS, and Desktop JVM using Compose Multiplatform. Shared app code lives in `composeApp/src/commonMain/kotlin/jose/android/hypermotiontracker`, with shared Compose resources in `composeApp/src/commonMain/composeResources`. Platform-specific Kotlin belongs in `androidMain`, `iosMain`, and `jvmMain`. Android resources and the manifest are under `composeApp/src/androidMain`. iOS entry-point SwiftUI and Xcode files live in `iosApp/`. Shared tests are currently in `composeApp/src/commonTest/kotlin`.

As the app grows, keep business logic and UI state in `commonMain`; use platform source sets only for platform APIs and thin adapters. The planned architecture is `data/`, `domain/`, and `presentation/` under `commonMain`.

## Build, Test, and Development Commands

Use the Gradle wrapper from the repository root:

```powershell
.\gradlew.bat :composeApp:assembleDebug
```

Builds the Android debug APK.

```powershell
.\gradlew.bat :composeApp:run
```

Runs the Desktop JVM app.

```powershell
.\gradlew.bat :composeApp:allTests
```

Runs Kotlin Multiplatform tests where supported by the local environment.

```powershell
.\gradlew.bat :composeApp:build
```

Performs a fuller build and verification pass. For iOS, open `iosApp/` in Xcode and run the app there.

## Coding Style & Naming Conventions

Use Kotlin idioms and the existing package namespace, `jose.android.hypermotiontracker`. Prefer 4-space indentation, trailing commas in multiline calls, and concise Compose functions. Name composables in `PascalCase`, classes in `PascalCase`, functions and properties in `camelCase`, and constants in `UPPER_SNAKE_CASE`. Keep shared APIs platform-neutral; if an API needs `expect/actual`, place `expect` declarations in `commonMain` and implementations in the relevant platform source sets.

## Testing Guidelines

Use `kotlin.test` for shared tests. Place common tests in `composeApp/src/commonTest/kotlin` and mirror production package paths. Name test classes after the unit under test, for example `StandingRepositoryTest`, and use descriptive test method names. Add tests for domain rules, mappers, caching behavior, and state reducers before platform UI tests.

## Commit & Pull Request Guidelines

Git history is minimal, so use short imperative commit messages such as `Add standings screen` or `Fix desktop startup`. Keep each commit focused on one change. Pull requests should include a concise description, linked issue or task when available, test commands run, and screenshots or screen recordings for UI changes on Android/Desktop/iOS when relevant. Note any platform-specific limitations or follow-up work explicitly.

## Security & Configuration Tips

Do not commit `local.properties`, API keys, signing files, or generated build outputs. Keep dependency versions centralized in `gradle/libs.versions.toml`.
