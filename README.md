# Michi

**Michi** to aplikacja mobilna na Androida pełniąca funkcję osobistego dziennika podróży. Umożliwia dokumentowanie odbytych wyjazdów, wizualizację tras z podziałem na środki transportu na interaktywnej mapie oraz analizę statystyk podróżniczych.

Projekt realizowany w ramach zajęć **Programowanie urządzeń mobilnych** oraz **Projekt zespołowy (2026/27)**.
## Stack technologiczny

- **Język:** Kotlin
- **UI:** Jetpack Compose, Material 3
- **Architektura:** Clean Architecture / MVVM
- **Dependency Injection:** Hilt
- **Nawigacja:** Type-Safe Navigation Compose (`kotlinx-serialization`)
- **Sieć:** Retrofit, OkHttp, Kotlinx Serialization
- **Pamięć lokalna:** DataStore (szyfrowany kluczem z Android Keystore)
- **Jakość kodu i CI/CD:** `ktlint`, `detekt`, Android Lint, pre-commit hook, GitHub Actions

## Jak uruchomić projekt lokalnie

1. Sklonuj repozytorium:
   ```bash
   git clone https://github.com/Projekt-zespolowy-s7-PAM-2026/PUM-s7-PAM-2026-mobile-app.git
   ```
2. Otwórz katalog projektu w **Android Studio**.
3. Zsynchronizuj projekt z Gradle (`Sync Project with Gradle Files`).
4. Uruchom aplikację na emulatorze lub fizycznym urządzeniu (`Run`).

## Jakość kodu

Przed każdym commitem uruchamiane są automatyczne sprawdzenia statyczne (`pre-commit` hook). Można je również wywołać ręcznie:

```bash
./gradlew ktlintCheck detekt lintDebug
```

Automatyczne formatowanie kodu:

```bash
./gradlew ktlintFormat
```

## Struktura projektu

- `data/local` – bezpieczne przechowywanie sesji (`TokenManager`)
- `data/remote` – komunikacja z API (Retrofit / DTO)
- `data/repository` – implementacje repozytoriów
- `di` – moduły Hilt (`StorageModule`, `NetworkModule`, `RepositoryModule`)
- `domain` – modele domenowe i interfejsy repozytoriów
- `navigation` – type-safe trasy (`Screen`) oraz `AppNavigation`
- `ui` – motyw graficzny (`MichiTheme`) i ekrany (`auth`, `home`, `trips`, `map`, `stats`, `explore`, `profile`)
