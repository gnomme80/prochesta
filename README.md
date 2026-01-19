# Prochesta

**Prochesta** is a native Android application for game streaming to multiple platforms including YouTube, Twitch, Kick, and custom RTMP endpoints. Built with modern Android development practices using Kotlin and Jetpack Compose.

## Features

- 🎮 **Game Screen Capture**: Stream your mobile games with Android 14+ app-specific capture support
- 🎙️ **Audio Mixing**: Capture game audio and microphone with adjustable volumes
- 📺 **Multi-Platform Support**: Stream to YouTube, Twitch, Kick, or custom RTMP servers
- 💾 **Local Recording**: Record streams locally while streaming
- 🎨 **Material 3 UI**: Modern, intuitive interface built with Jetpack Compose
- ⚙️ **Customizable Settings**: Configure resolution, bitrate, FPS, and audio settings

## Technical Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose with Material 3
- **Architecture**: MVVM + Clean Architecture
- **Dependency Injection**: Hilt
- **Async Operations**: Coroutines & Flow
- **Network**: Retrofit + OkHttp
- **Streaming**: RootEncoder (RTMP streaming library)
- **Storage**: DataStore (Preferences)
- **Min SDK**: API 29 (Android 10)
- **Target SDK**: API 34 (Android 14)

## Project Structure

```
app/
├── src/main/
│   ├── java/com/prochesta/app/
│   │   ├── data/
│   │   │   ├── api/           # API interfaces (YouTube, etc.)
│   │   │   └── repository/    # Data repositories
│   │   ├── service/           # Background services (StreamService)
│   │   ├── ui/
│   │   │   ├── navigation/    # Navigation setup
│   │   │   ├── screens/       # Compose screens
│   │   │   └── theme/         # Material 3 theme
│   │   ├── viewmodel/         # ViewModels
│   │   ├── MainActivity.kt
│   │   └── ProchestaApp.kt
│   └── res/                   # Resources (strings, themes, icons)
└── build.gradle.kts
```

## Key Components

### StreamService
The core foreground service that manages:
- MediaProjection for screen capture
- Audio capture (game audio + microphone)
- RTMP streaming via RootEncoder
- Local recording
- Connection status monitoring

### UI Screens
- **HomeScreen**: Main dashboard with stream history
- **StreamSetupScreen**: Configure platform and stream settings
- **SettingsScreen**: Video and audio settings

### Repositories
- **SettingsRepository**: Manages app preferences using DataStore
- **YouTubeApiService**: Interface for YouTube Data API v3 integration

## Implementation Phases

### Phase 1: Foundation ✅
- [x] Android project setup with Hilt, Compose, and Navigation
- [x] Basic UI structure and theme
- [x] Service structure and permissions

### Phase 2: Capture & Display (In Progress)
- [ ] MediaProjection request flow implementation
- [ ] RootEncoder integration
- [ ] Local recording functionality
- [ ] Audio capture and mixing

### Phase 3: Networking & Custom RTMP
- [ ] RTMP streaming implementation
- [ ] Connection management
- [ ] Stream quality monitoring

### Phase 4: YouTube Integration
- [ ] Google Sign-In
- [ ] YouTube API integration
- [ ] Live broadcast creation workflow

### Phase 5: Polish & Advanced Features
- [ ] Floating overlay controls
- [ ] Facecam support
- [ ] Notification controls
- [ ] Stream analytics

## Permissions

The app requires the following permissions:
- `INTERNET`: Network access for streaming
- `RECORD_AUDIO`: Microphone access
- `CAMERA`: Facecam feature (optional)
- `FOREGROUND_SERVICE`: Background streaming
- `FOREGROUND_SERVICE_MEDIA_PROJECTION`: Screen capture
- `FOREGROUND_SERVICE_MICROPHONE`: Audio capture
- `POST_NOTIFICATIONS`: Stream notifications
- `SYSTEM_ALERT_WINDOW`: Floating overlay controls

## Building the Project

1. Clone the repository:
   ```bash
   git clone https://github.com/gnomme80/prochesta.git
   cd prochesta
   ```

2. Open the project in Android Studio (Hedgehog or newer)

3. Sync Gradle dependencies

4. Build and run on a device or emulator (API 29+)

## Configuration

### YouTube API Setup
To enable YouTube streaming:
1. Create a project in [Google Cloud Console](https://console.cloud.google.com)
2. Enable YouTube Data API v3
3. Create OAuth 2.0 credentials
4. Add credentials to the app

### Custom RTMP
Configure custom RTMP endpoints in the Stream Setup screen:
- RTMP URL: `rtmp://your-server/live`
- Stream Key: Your unique stream key

## Dependencies

Key dependencies include:
- RootEncoder: `com.github.pedroSG94.RootEncoder:library:2.2.9`
- Hilt: `com.google.dagger:hilt-android:2.48`
- Compose BOM: `androidx.compose:compose-bom:2023.10.01`
- Retrofit: `com.squareup.retrofit2:retrofit:2.9.0`
- DataStore: `androidx.datastore:datastore-preferences:1.0.0`

See [`app/build.gradle.kts`](app/build.gradle.kts) for the complete list.

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Acknowledgments

- [RootEncoder](https://github.com/pedroSG94/RootEncoder) for RTMP streaming capabilities
- Android Jetpack team for modern development tools
- The open-source community

## Roadmap

- [ ] Complete MediaProjection implementation
- [ ] Add Twitch OAuth integration
- [ ] Add Kick streaming support
- [ ] Implement chat overlay
- [ ] Add stream analytics dashboard
- [ ] Support for multiple simultaneous streams
- [ ] Cloud relay service integration

## Support

For issues, questions, or suggestions, please open an issue on GitHub.

---

Made with ❤️ for the mobile streaming community
