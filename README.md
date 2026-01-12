# Tikkie Android App Clone

A clone of the Tikkie payment request app built with Kotlin and Jetpack Compose.

[![Android CI](https://github.com/yourusername/tikkie-android-tests/workflows/Android%20CI/badge.svg)](https://github.com/yourusername/tikkie-android-tests/actions)
[![ktlint](https://img.shields.io/badge/code%20style-%E2%9D%A4-FF4081.svg)](https://ktlint.github.io/)
[![Kotlin Version](https://img.shields.io/badge/kotlin-1.9.20-blue.svg)](https://kotlinlang.org)

> **Note:** This is a demo project for educational purposes showcasing modern Android development practices.

## Features

### Implemented Flows

1. **Make Payment Request**
   - Step 1: Enter amount (max €950)
   - Step 2: Enter description
   - Step 3: Share payment request via WhatsApp or other apps
   - Step 4: Success screen with green checkmark and "Payment is in clipboard feel free to share" message
   - "Go to payments" button returns to main screen with newly created payment visible

2. **View Paid Request Details**
   - Click on any payment in the list to view details
   - Expand/collapse payment details
   - View Tikkie ID, execution date, and payer information

## Tech Stack

- **Language**: Kotlin 1.9.20
- **UI Framework**: Jetpack Compose with Material 3
- **Architecture**: Clean Architecture + MVVM
- **Dependency Injection**: Koin 3.5.0
- **Navigation**: Jetpack Navigation Compose
- **Async**: Kotlin Coroutines + Flow
- **Data Storage**: In-memory (MutableStateFlow)
- **Build Tools**: Gradle with Kotlin DSL

## Code Quality Tools

This project uses industry-standard tools to maintain code quality:

- **ktlint** - Kotlin code style checker and formatter
- **detekt** - Static code analysis for Kotlin
- **Android Lint** - Official Android linting tool
- **EditorConfig** - Consistent coding styles across editors
- **GitHub Actions** - Automated CI/CD pipeline

See [LINTING_GUIDE.md](LINTING_GUIDE.md) for detailed information.

## Project Structure

```
app/src/main/java/com/tikkie/
├── TikkieApplication.kt          # Application class with Koin setup
├── MainActivity.kt                # Main activity
├── data/
│   ├── model/                    # Data models
│   │   └── PaymentRequest.kt
│   └── repository/               # Repository layer (mock data)
│       ├── PaymentRepository.kt
│       └── PaymentRepositoryImpl.kt
├── di/
│   └── AppModule.kt              # Koin DI modules
├── navigation/
│   ├── NavGraph.kt               # Navigation routes
│   └── TikkieNavHost.kt          # Navigation host setup
├── presentation/
│   ├── main/                     # Main screen
│   ├── request/                  # Payment request flow (3 steps)
│   └── details/                  # Payment details screen
└── ui/
    ├── components/               # Reusable UI components
    └── theme/                    # Theme, colors, typography
```

## Setup Instructions

### Prerequisites

- **Android Studio**: Hedgehog (2023.1.1) or later
- **JDK**: 17 or later
- **Android SDK**: API 24+ (Android 7.0)
- **Gradle**: 8.2+ (included via wrapper)

### Quick Start

1. **Clone the repository**

   ```bash
   git clone <repository-url>
   cd tikkie-android-tests
   ```

2. **Configure SDK Path** (if needed)
   - Open `local.properties`
   - Set `sdk.dir` to your Android SDK location
   - Example (Windows): `sdk.dir=C:\\Users\\YourName\\AppData\\Local\\Android\\Sdk`
   - Example (Mac/Linux): `sdk.dir=/Users/YourName/Library/Android/sdk`

3. **Setup Git Hooks** (Recommended)

   **Linux/Mac:**

   ```bash
   chmod +x scripts/setup-git-hooks.sh
   ./scripts/setup-git-hooks.sh
   ```

   **Windows:**

   ```cmd
   scripts\setup-git-hooks.bat
   ```

4. **Build and Run**

   ```bash
   # Using Gradle wrapper
   ./gradlew assembleDebug
   
   # Or open in Android Studio and click Run
   ```

### Code Quality Checks

Before committing, run code quality checks:

**Linux/Mac:**

```bash
chmod +x scripts/code-quality.sh
./scripts/code-quality.sh
```

**Windows:**

```cmd
scripts\code-quality.bat
```

Or run individual checks:

```bash
# Format code
./gradlew ktlintFormat

# Check code style
./gradlew ktlintCheck

# Run static analysis
./gradlew detekt

# Run all checks
./gradlew ktlintCheck detekt lint build
```

## Mock Data

The app comes with pre-populated mock data:

- **Dinner** - €21.50 (Paid, expired)
- **Help friends** - €350.00 (Paid, expired)
- **Coffee** - €5.80 (Paid, expired)

New payment requests created through the app will be added to the top of the list.

## UI Design

The app closely matches the Tikkie Android app design with:

- Dark theme with custom purple/teal color scheme
- Material Design 3 components
- Smooth animations and transitions
- Edge-to-edge display
- Bottom navigation bar
- Floating action buttons

## API Integration

Currently, all API calls are mocked. To integrate with a real backend:

1. Update `PaymentRepositoryImpl` to use actual API calls
2. Add networking library (e.g., Retrofit, Ktor)
3. Implement proper error handling
4. Add loading states

## Project Configuration Files

| File | Purpose |
|------|---------|
| `.gitignore` | Git ignore rules for Android projects |
| `.editorconfig` | Code style settings for editors |
| `.ktlint` | Kotlin linting configuration |
| `detekt.yml` | Static analysis rules |
| `.gitattributes` | Git attributes for file handling |
| `gradle.properties` | Gradle performance optimizations |
| `proguard-rules.pro` | R8/ProGuard rules for release builds |

## Documentation

- [Setup Guide](SETUP_GUIDE.md) - Detailed setup instructions
- [Linting Guide](LINTING_GUIDE.md) - Code quality tools and usage
- [Development Best Practices](DEVELOPMENT_BEST_PRACTICES.md) - Coding standards and patterns
- [Contributing Guide](CONTRIBUTING.md) - How to contribute to this project
- [Code of Conduct](CODE_OF_CONDUCT.md) - Community guidelines
- [Quick Reference](QUICK_REFERENCE.md) - Quick development reference
- [Changes Applied](CHANGES_APPLIED.md) - Project change log

## GitHub Actions CI/CD

This project includes automated CI/CD:

- ✅ Automated code linting (ktlint, detekt)
- ✅ Build verification
- ✅ Test execution
- ✅ Report generation and archival
- ✅ Dependabot for dependency updates

See `.github/workflows/android-ci.yml` for configuration.

## Contributing

We welcome contributions! Please read [CONTRIBUTING.md](CONTRIBUTING.md) before submitting PRs.

### Before Submitting a PR

1. Run code quality checks: `./scripts/code-quality.sh`
2. Ensure all tests pass
3. Update documentation if needed
4. Follow the [Conventional Commits](https://www.conventionalcommits.org/) specification
5. Fill out the pull request template

## Future Enhancements

- [ ] Add tests (Unit, Integration, UI)
- [ ] Integrate real Tikkie API
- [ ] Persistent storage (Room Database)
- [ ] Pull-to-refresh functionality
- [ ] Search and filter payments
- [ ] Payment deletion confirmation dialog
- [ ] QR code generation and scanning
- [ ] Payment status updates
- [ ] Push notifications
- [ ] Localization support
- [ ] Dark/Light theme toggle

## Troubleshooting

### Common Issues

**Build fails with "SDK location not found"**

- Create `local.properties` file and set `sdk.dir` path

**ktlint/detekt checks fail**

- Run `./gradlew ktlintFormat` to auto-fix style issues
- Review detekt report at `build/reports/detekt/detekt.html`

**Gradle sync fails**

- Clean build: `./gradlew clean`
- Refresh dependencies: `./gradlew build --refresh-dependencies`
- Invalidate caches in Android Studio: `File → Invalidate Caches / Restart`

See [LINTING_GUIDE.md](LINTING_GUIDE.md#troubleshooting) for more solutions.

## Performance Optimizations

This project includes several performance optimizations:

- ✅ Gradle build caching enabled
- ✅ Parallel execution enabled
- ✅ Configuration on demand
- ✅ Incremental Kotlin compilation
- ✅ R8 code shrinking for release builds
- ✅ Non-transitive R classes
- ✅ Build feature flags optimized

## Security

- ProGuard/R8 minification enabled for release builds
- Secure coding practices documented
- No hardcoded secrets or API keys
- See [DEVELOPMENT_BEST_PRACTICES.md](DEVELOPMENT_BEST_PRACTICES.md#security)

## License

This is a demo project for educational purposes.

## Acknowledgments

- Design inspiration from the official Tikkie app
- Built with modern Android development best practices
- Community-driven code quality tools

## Support

For questions or issues:

1. Check the documentation files
2. Search existing GitHub issues
3. Create a new issue with details

---

**Built with ❤️ using Kotlin and Jetpack Compose**
