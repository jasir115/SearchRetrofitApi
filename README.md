# GitHub Search App (SearchRetrofitApi)

A modern Android application built with **Jetpack Compose** and **Retrofit** that allows users to search for GitHub profiles in real-time. This project demonstrates best practices in Android development, including MVI/MVVM architecture, Flow-based state management, and professional UI design.

## 🚀 Features

- **Real-time Search**: Search for GitHub users as you type.
- **Debounced Input**: Optimized network calls using Kotlin Flow `debounce` to reduce API overhead.
- **State-driven UI**: Robust handling of Loading, Success, Empty, and Error states.
- **Modern UI/UX**: Professional GitHub-inspired theme using Material 3.
- **Image Loading**: Asynchronous avatar loading using Coil 3.
- **Responsive Layout**: Clean list view with detailed user cards.

## 🛠 Tech Stack

- **Language**: [Kotlin](https://kotlinlang.org/)
- **UI Framework**: [Jetpack Compose](https://developer.android.com/jetpack/compose)
- **Networking**: [Retrofit 2](https://square.github.io/retrofit/)
- **Dependency Management**: Gradle Version Catalog (toml)
- **Async & Streams**: [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html) & [Flow](https://kotlinlang.org/docs/flow.html)
- **Image Loading**: [Coil 3](https://coil-kt.github.io/coil/)
- **Architecture**: MVVM (Model-View-ViewModel)

## 📂 Project Structure

```text
com.example.searchretrofitapi/
├── data/
│   ├── model/         # Data classes (SearchResponse, GitHubUser)
│   ├── remote/        # Retrofit API interface & Instance
│   └── repository/    # Data repository logic
├── ui/
│   ├── screen/        # Compose Screens & ViewModels
│   └── theme/         # Material 3 Theme, Colors, and Typography
└── MainActivity.kt    # Entry point
```

## ⚙️ Setup Instructions

1. **Clone the repository**:
   ```bash
   git clone https://github.com/your-username/SearchRetrofitApi.git
   ```
2. **Open in Android Studio**:
   - Use Android Studio Ladybug or newer.
3. **Sync Gradle**:
   - Wait for the project to sync and download dependencies.
4. **Run the App**:
   - Connect an emulator or physical device (Min SDK 35).

## 📝 License

This project is open-source and available under the [MIT License](LICENSE).

---

*Developed with ❤️ as a demonstration of modern Android development.*
