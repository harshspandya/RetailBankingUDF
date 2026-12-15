# RetailBankingUDF
# Retail Banking Application Demo Using MVVM with UDF (Unidirectional Flow)

# Chosen Pattern: Clean Architecture + MVVM with Unidirectional Data Flow (UDF)
# Three Distinct Layers (domain ← data, domain ← ui)

# Domain Layer (domain/): Pure Kotlin models, repository interfaces, and use cases (ValidateAndLoginUseCase, GetAccountSummaryUseCase). It has zero Android framework dependencies, making business rules fast and trivial to unit test on the JVM.

# Data Layer (data/): Implements repository contracts using Retrofit (BankingApiService) for GET /users and a local MockAccountDataSource for banking accounts. Maps network DTOs (UserDto) to domain models (Customer) so API schema changes never leak into the UI.

# Presentation Layer (ui/): Jetpack Compose screens paired with Hilt-injected @HiltViewModels exposing immutable StateFlow<UiState> collected lifecycle-safely via collectAsStateWithLifecycle().

# Why MVVM + UDF over MVI or Legacy LiveData?
# Jetpack Compose alignment: Compose is declarative and state-driven; a single immutable UiState StateFlow prevents partial/inconsistent UI states while avoiding the boilerplate of full MVI reducer/middleware pipelines for a 5-screen app.

# Avoiding Repeated API Requests Across Tabs: HomeViewModel is scoped to the authenticated MainGraphRoute NavBackStackEntry (rather than recreated per tab) and triggers loadAccountSummary() once in init {}. Combined with launchSingleTop = true, saveState = true, and restoreState = true on NavigationBar items, switching between Home, Payments, Cards, and Profile preserves scroll/UI state and never re-hits /users unless the user explicitly pulls to refresh or taps Retry.

# Security & Assessment Compliance: AuthRepositoryImpl validates credentials in memory (testuser / Password123), tracks only an in-memory isLoggedIn: StateFlow<Boolean> session flag, and never persists passwords to SharedPreferences or DataStore.

# A feature-and-layer-aligned Clean Architecture structure inside a single :app module keeps separation of concerns crisp while avoiding unnecessary multi-module boilerplate for an assessment:

## 📁 Project Structure

```text
RetailBankApp/
├── gradle/
│   └── libs.versions.toml
├── build.gradle.kts
├── settings.gradle.kts
├── README.md
└── app/
    ├── build.gradle.kts
    └── src/
        ├── main/
        │   ├── AndroidManifest.xml
        │   ├── res/
        │   │   ├── drawable/
        │   │   │   └── ic_bank_logo.xml
        │   │   └── values/
        │   │       ├── strings.xml
        │   │       └── themes.xml
        │   └── java/com/retailbank/app/
        │       ├── RetailBankApplication.kt
        │       ├── MainActivity.kt
        │       ├── di/
        │       │   ├── NetworkModule.kt
        │       │   └── RepositoryModule.kt
        │       ├── domain/
        │       │   ├── model/
        │       │   │   ├── AccountSummary.kt
        │       │   │   ├── BankAccount.kt
        │       │   │   ├── Customer.kt
        │       │   │   └── LoginValidationResult.kt
        │       │   ├── repository/
        │       │   │   ├── AuthRepository.kt
        │       │   │   └── BankingRepository.kt
        │       │   └── usecase/
        │       │       ├── GetAccountSummaryUseCase.kt
        │       │       └── ValidateAndLoginUseCase.kt
        │       ├── data/
        │       │   ├── local/
        │       │   │   └── MockAccountDataSource.kt
        │       │   ├── remote/
        │       │   │   ├── BankingApiService.kt
        │       │   │   └── dto/
        │       │   │       └── UserDto.kt
        │       │   └── repository/
        │       │       ├── AuthRepositoryImpl.kt
        │       │       └── BankingRepositoryImpl.kt
        │       └── ui/
        │           ├── navigation/
        │           │   ├── BankNavHost.kt
        │           │   ├── Routes.kt
        │           │   └── BottomNavItem.kt
        │           ├── theme/
        │           │   ├── Color.kt
        │           │   └── Theme.kt
        │           ├── splash/
        │           │   └── SplashScreen.kt
        │           ├── login/
        │           │   ├── LoginScreen.kt
        │           │   ├── LoginUiState.kt
        │           │   └── LoginViewModel.kt
        │           ├── main/
        │           │   └── MainScaffold.kt
        │           ├── home/
        │           │   ├── HomeScreen.kt
        │           │   ├── HomeUiState.kt
        │           │   └── HomeViewModel.kt
        │           ├── accountdetail/
        │           │   └── AccountDetailScreen.kt
        │           ├── payments/
        │           │   └── PaymentsScreen.kt
        │           ├── cards/
        │           │   └── CardsScreen.kt
        │           └── profile/
        │               └── ProfileScreen.kt
        ├── test/java/com/retailbank/app/
        │   ├── domain/usecase/
        │   │   └── ValidateAndLoginUseCaseTest.kt
        │   ├── data/repository/
        │   │   └── BankingRepositoryImplTest.kt
        │   └── ui/home/
        │       └── HomeViewModelTest.kt
        └── androidTest/java/com/retailbank/app/
            └── ui/login/
                └── LoginScreenTest.kt
```
