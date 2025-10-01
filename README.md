# Ultimate Music App

A comprehensive music application built with Android Jetpack Compose, featuring Firebase authentication, local music storage, online music search, and multilingual support (English/Myanmar).

## Features

### 🎵 Core Features
- **Splash Screen**: Beautiful animated splash screen with app branding
- **Authentication**: Firebase-based login and registration system
- **Music Library**: Local music storage and management
- **Online Search**: Search and discover music from online sources
- **Recent Tracks**: Track and display recently played music
- **Rating System**: Rate songs with 5-star rating system
- **Multilingual Support**: English and Myanmar language support

### 🏗️ Architecture
- **MVVM Architecture**: Clean separation of concerns
- **Jetpack Compose**: Modern UI toolkit for Android
- **Hilt**: Dependency injection framework
- **Room Database**: Local data persistence
- **Retrofit + OkHttp**: Network communication
- **Moshi**: JSON serialization/deserialization
- **Firebase**: Authentication and cloud storage
- **Media3 ExoPlayer**: Advanced media playback

### 📱 User Interface
- **Material Design 3**: Modern, beautiful UI components
- **Bottom Navigation**: Easy access to main features
- **Responsive Design**: Optimized for different screen sizes
- **Dark/Light Theme**: Automatic theme adaptation
- **Smooth Animations**: Engaging user experience

## Project Structure

```
app/
├── src/main/java/com/sboyx/ultimate_music/
│   ├── data/
│   │   ├── local/           # Room database and DAOs
│   │   ├── model/           # Data models
│   │   ├── remote/          # API services
│   │   └── repository/      # Data repositories
│   ├── di/                  # Dependency injection modules
│   ├── service/             # Background services
│   ├── ui/
│   │   ├── components/      # Reusable UI components
│   │   ├── localization/    # Language support
│   │   ├── navigation/      # Navigation setup
│   │   ├── screens/        # Screen composables
│   │   ├── theme/          # App theming
│   │   └── viewmodel/       # ViewModels
│   ├── MainActivity.kt
│   └── UltimateMusicApplication.kt
```

## Setup Instructions

### Prerequisites
- Android Studio Arctic Fox or later
- Android SDK 24+ (Android 7.0)
- Kotlin 1.8.0+
- Gradle 8.0+

### Firebase Setup
1. Create a new Firebase project at [Firebase Console](https://console.firebase.google.com/)
2. Add your Android app to the project
3. Download `google-services.json` and place it in the `app/` directory
4. Enable Authentication in Firebase Console
5. Enable Firestore Database in Firebase Console

### Installation
1. Clone the repository:
   ```bash
   git clone <repository-url>
   cd ultimate-music
   ```

2. Open the project in Android Studio

3. Sync the project with Gradle files

4. Build and run the app on your device or emulator

### Configuration

#### API Configuration
Update the API base URL in `ApiClient.kt`:
```kotlin
private val retrofit = Retrofit.Builder()
    .baseUrl("https://your-api-endpoint.com/v1/") // Replace with actual API
    .build()
```

#### Permissions
The app requires the following permissions (already configured in AndroidManifest.xml):
- `INTERNET` - For online music search
- `ACCESS_NETWORK_STATE` - Network state monitoring
- `READ_EXTERNAL_STORAGE` - Access local music files
- `READ_MEDIA_AUDIO` - Access audio files (Android 13+)
- `WAKE_LOCK` - Keep device awake during playback
- `FOREGROUND_SERVICE` - Background music playback

## Usage

### First Time Setup
1. Launch the app
2. Create a new account or sign in
3. The app will automatically populate with sample music data
4. Explore the different tabs: Home, Recent, Profile

### Features Usage

#### Home Tab
- View your local music library
- Search for music online using the "Search Online" button
- Play songs by tapping the play button
- Rate songs using the star rating system

#### Recent Tab
- View recently played tracks
- Clear recent history if needed
- Play songs from recent history

#### Profile Tab
- View user information
- Change language (English/Myanmar)
- Rate the app
- Logout from the account

## Technical Details

### Dependencies
- **Compose BOM**: 2024.09.00
- **Navigation Compose**: 2.8.4
- **Firebase BOM**: 33.7.0
- **Retrofit**: 2.11.0
- **OkHttp**: 4.12.0
- **Moshi**: 1.15.1
- **Room**: 2.6.1
- **Hilt**: 2.51.1
- **Media3**: 1.4.1
- **Coil**: 2.7.0

### Database Schema
- **Songs**: Store music metadata and ratings
- **Recent Tracks**: Track playback history
- **Playlists**: User-created playlists
- **Users**: User profile information

### API Integration
The app is designed to work with a music API that provides:
- Music search functionality
- Trending music
- Music recommendations
- Song metadata and streaming URLs

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Support

For support and questions, please open an issue in the repository or contact the development team.

## Future Enhancements

- [ ] Playlist creation and management
- [ ] Music streaming integration
- [ ] Social features (sharing, following)
- [ ] Advanced audio effects
- [ ] Offline music download
- [ ] Music recommendation engine
- [ ] Podcast support
- [ ] Music video playback
