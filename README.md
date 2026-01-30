# User List App

Android app fetching users from JSONPlaceholder API using **Clean Architecture**, **MVVM**, **Hilt**, **Retrofit + OkHttp**, and **Kotlin Coroutines & Flow**.

## Screenshots

| User List | User Detail |
|-----------|-------------|
| <img src="docs/ss/users.png" width="250" /> | <img src="docs/ss/users_detail.png" width="250" /> |

## Architecture

```
app/src/main/java/com/rfaturriza/test_bank_dki/
├── App.kt                          # Hilt Application
├── MainActivity.kt                 # Entry point
├── data/
│   ├── remote/
│   │   ├── api/UserApi.kt         # Retrofit interface
│   │   └── dto/
│   │       ├── UserDto.kt         # Data transfer objects
│   │       └── UserMapper.kt      # DTO to domain mappers
│   └── repository/
│       └── UserRepositoryImpl.kt  # Repository implementation
├── di/
│   ├── NetworkModule.kt           # OkHttp, Retrofit, UserApi
│   └── RepositoryModule.kt        # Repository binding
├── domain/
│   ├── model/User.kt              # Domain entity
│   ├── repository/UserRepository.kt
│   └── usecase/
│       ├── GetUsersUseCase.kt
│       └── GetUserByIdUseCase.kt
└── presentation/
    ├── navigation/NavGraph.kt
    ├── userlist/
    │   ├── UserListScreen.kt
    │   ├── UserListState.kt
    │   └── UserListViewModel.kt
    └── userdetail/
        ├── UserDetailScreen.kt
        ├── UserDetailState.kt
        └── UserDetailViewModel.kt
```

## Features

- ✅ **User List**: LazyColumn displaying name & email
- ✅ **User Detail**: Full user info (address, company, phone, website)
- ✅ **Loading State**: CircularProgressIndicator while fetching
- ✅ **Error Handling**: Error message with Retry button
- ✅ **Navigation**: Compose Navigation between screens

## Tech Stack

| Category | Library |
|----------|---------|
| DI | Hilt 2.51.1 |
| Networking | Retrofit 2.11.0 + OkHttp 4.12.0 |
| Async | Kotlin Coroutines + Flow |
| UI | Jetpack Compose + Material3 |
| Navigation | Navigation Compose 2.8.5 |
| Architecture | Clean Architecture + MVVM |

## API

- Base URL: `https://jsonplaceholder.typicode.com/`
- Endpoints:
  - `GET /users` - Get all users
  - `GET /users/{id}` - Get user by ID

## How to Run

1. Clone the repository
2. Open in Android Studio
3. Sync Gradle
4. Run on emulator or device

## License

MIT
