# RetailBankingUDF
# Retail Banking Application Demo Using MVVM with UDF (Unidirectional Flow)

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