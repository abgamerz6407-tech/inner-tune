# Inner Tune 🎵

An ad-free Android music player for Spotify with shuffle mode enabled and background playback capabilities.

## Features

✨ **Key Features:**
- Ad-free music playback
- Shuffle mode enabled by default
- Background playback support
- Built with Jetpack Compose
- ExoPlayer integration
- Room Database for local storage
- Hilt Dependency Injection

## Tech Stack

- **UI Framework:** Jetpack Compose
- **Audio Playback:** Media3 ExoPlayer
- **Database:** Room Database
- **Networking:** Retrofit + OkHttp
- **Dependency Injection:** Hilt
- **Language:** Kotlin
- **Build System:** Gradle

## Project Structure

```
app/
├── src/main/
│   ├── kotlin/com/abgamerz/innertune/
│   │   ├── MainActivity.kt          # Main activity
│   │   ├── InnerTuneApp.kt          # Application class
│   │   ├── data/                    # Data layer
│   │   │   ├── db/                  # Room Database
│   │   │   ├── model/               # Data models
│   │   │   └── remote/              # Spotify API calls
│   │   ├── service/                 # Playback service
│   │   └── ui/                      # UI components
│   │       ├── screens/             # Compose screens
│   │       └── theme/               # Theme configuration
│   └── AndroidManifest.xml
├── build.gradle.kts                 # App build configuration
└── proguard-rules.pro              # ProGuard rules
```

## Getting Started

### Prerequisites
- Android Studio Arctic Fox or newer
- Android SDK 24+
- Kotlin 1.9.0+

### Setup

1. Clone the repository:
```bash
git clone https://github.com/abgamerz6407-tech/inner-tune.git
cd inner-tune
```

2. Open in Android Studio

3. Sync Gradle files

4. Build and run on an emulator or device

## Development

### Build Debug APK
```bash
./gradlew assembleDebug
```

### Build Release APK
```bash
./gradlew assembleRelease
```

### Run Tests
```bash
./gradlew test
```

## Spotify Integration

To integrate with Spotify Web API:

1. Register your app at [Spotify Developer Dashboard](https://developer.spotify.com/dashboard)
2. Get your Client ID and Client Secret
3. Implement OAuth 2.0 authentication
4. Use the Spotify Web API for track streaming

## Background Playback

The app includes a `PlaybackService` that handles:
- Music playback in the background
- Foreground notification
- Media controls

## License

Licensed under the Apache License 2.0 - see LICENSE file for details

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## Contact

For questions or suggestions, reach out at your-email@example.com

---

Made with ❤️ by abgamerz6407-tech
