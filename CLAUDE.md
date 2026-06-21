# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build Commands

```bash
# Build debug APK
./gradlew assembleDebug

# Build release APK
./gradlew assembleRelease

# Run all unit tests
./gradlew test

# Run tests for a specific module
./gradlew :feature:auth:login:test

# Run a single test class
./gradlew :feature:auth:login:test --tests "com.example.greentasty.auth.login.LoginViewModelTest"

# Full build + all checks
./gradlew build
```

## Project Configuration

- **App:** Green&Tasty (`com.example.greentasty`), restaurant browsing and table booking app
- **compileSdk:** 36, **minSdk:** 24, **targetSdk:** 35
- **Kotlin:** 2.1.20, **AGP:** 9.0.0
- **Backend:** AWS API Gateway — `14hmujl0v1.execute-api.eu-west-1.amazonaws.com/api`
- Dependencies managed via `gradle/libs.versions.toml`
- Convention plugins in `build-logic/convention/` — use `greentasty.android.library.compose` for feature/uikit modules, `greentasty.android.application.compose` for `:app`

## Module Structure

```
:app                              ← single Activity, Koin init, root nav host
:feature:auth:login
:feature:auth:register
:feature:dashboard:home           ← also contains location detail + menu sub-features
:feature:dashboard:book_table
:feature:dashboard:reservations
:feature:dashboard:profile
:feature:dashboard:shared         ← shared domain models, mappers, reusable cards
:uikit:foundation                 ← design tokens (Palette, StyleManager, Dimens, Fonts)
:uikit:components                 ← reusable composables (BaseButton, BaseTextField, etc.)
:core:common                      ← base classes, AppRoute, global managers, shared models
:core:network                     ← Ktor HttpClient, BaseRepository, ApiConstants
:core:database                    ← DataStore, CryptoManager, SecureTokenStorage
:core:validation                  ← email/password validators + reusable validation composables
```

## Architecture: MVI + Clean Architecture

Every feature module follows this layout:

```
<feature>/
  data/
    network/       <Feature>Api.kt          — Ktor HTTP calls
    repository/    <Feature>RepositoryImpl  — extends BaseRepository
    model/         DTOs + mappers
  domain/
    repository/    <Feature>Repository.kt   — interface
    usecase/       <Action><Feature>UseCase — extends BaseUseCase<P, R>
    model/         domain models
  presentation/
    <Feature>Contract.kt   — sealed interface: State / Intent / Effect
    <Feature>ViewModel.kt  — @KoinViewModel, extends BaseViewModel
    <Feature>Screen.kt     — thin, wires ViewModel + NavController
    <Feature>Content.kt    — pure UI, receives state + postIntent lambda
  injection/
    <Feature>Module.kt     — @Module @ComponentScan
```

### Base Classes (`:core:common`)

**`BaseViewModel<S, I, E>`** — holds `StateFlow<S>` and a `Channel<E>` for one-shot effects. Update state with `setState { copy(...) }`, emit effects with `sendEffect(effect)`. `handleIntent(intent)` is the single override point; exceptions are caught and forwarded to `ErrorManager`. `showLoading()` / `hideLoading()` update a ref-counted `LoadingManager`.

**`BaseUseCase<P, R>`** — single `execute(params)` method, invoked via `operator fun invoke`. All use cases return `Result<T>`.

**`BaseRepository`** (`:core:network`) — `safeCall<T>` wraps Ktor calls and maps `ResponseException`, `SerializationException`, `TimeoutException`, `IOException` → typed `AppException` subtypes. Use `safeResult<T>` for `Result<T>` wrapping.

### Contract Pattern

Each screen defines a `sealed interface <Feature>Contract`:
- `Intent: UiIntent` — all user actions
- `State: UiState` — `data class`; computed/derived state lives here as `val` with `get()` (e.g., `val isFindTableEnabled get() = ...`)
- `Effect: UiEffect` — navigation and one-shot events, sent via Channel (never replayed on recomposition)

### Global State (singletons in `:core:common`)

- **`ErrorManager`** / **`SuccessManager`** — `Channel<String>`; `RootViewModel` observes and shows `ErrorContainer` / `SuccessContainer` banners (auto-dismiss after 3 s)
- **`LoadingManager`** — `MutableStateFlow<Boolean>` with `AtomicInteger` ref-count; `RootViewModel` shows a `LinearProgressIndicator`

## Dependency Injection (Koin 4.0 + KSP)

Modules use `@Module @ComponentScan("<package>")` — classes annotated `@Single`, `@Factory`, or `@KoinViewModel` in the scanned package are auto-registered. Module classes have no body. All modules are manually wired in `GreenTastyApplication.onCreate()`. Retrieve ViewModels in composables with `koinViewModel<T>()`.

## Navigation

Type-safe routes via serializable `sealed interface AppRoute` in `:core:common`. `NavController` is provided app-wide through `LocalNavigation` (CompositionLocal). The single `NavHost` is in `MainRoutes.kt` (`:app`). Bottom-tab navigation uses `popUpTo + saveState + restoreState` to preserve per-tab back stacks. Auth-guarded tabs (Profile, Reservations) show `AuthRequiredBottomSheet` for GUEST users.

## Networking (Ktor 3.0.3 + OkHttp)

Singleton `HttpClient` from `NetworkModule`: base URL set via `DefaultRequest`, `expectSuccess = true`, 15 s timeouts, `kotlinx.serialization` JSON (lenient, ignoreUnknownKeys). All endpoints are in `ApiConstants`. Response envelope: `NetworkResponseModel<T> { message, data }`. Pagination uses `PaginationResponseModel<T>` with `content`, `totalElements`, `totalPages`, `last`, `page`, `size`.

## Local Storage (`:core:database`)

- **`SecureTokenStorage`** — DataStore-backed, tokens encrypted with AES/GCM via `CryptoManager` (Android Keystore). Exposes each token as `Flow<String?>`.
- **`UserPreferencesDataSource`** — stores `AuthenticationRole` (AUTHENTICATED / GUEST) as a `Flow<AuthenticationRole>`.
- **Room** dependency is declared but no entities/DAOs exist yet — available for future use.

## Design System (`:uikit:foundation`)

- **`Palette`** — all color tokens (neutral scale, green scale, semantic colors, gradient brushes). Access via `BaseTheme.palette` or `LocalPalette.current`.
- **`StyleManager`** — all `TextStyle` tokens, accessed as `@Composable` properties on `BaseTheme.style`.
- **`Dimens`** — all spacing/size constants on `BaseTheme.dimens`.
- **Font:** Poppins (W200–W700 + italic variants).
- Use `DefaultPreview` (from `:uikit:foundation`) for all `@Preview` annotations.

## Auth Flow

`RootViewModel` observes `refreshTokenFlow` — non-null → AUTHENTICATED, null → GUEST + clears tokens. Splash always shows first (2 s delay) then navigates to Home. Guest users can browse Home/Menu/Locations/BookTable freely; Profile and Reservations require authentication.

## Testing

Test pattern: `StandardTestDispatcher`, MockK for mocking use cases/repositories, Turbine for `StateFlow` / `Channel` assertions. See `LoginViewModelTest` in `:feature:auth:login` as the reference example.
