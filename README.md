# RadioTV

An Android TV application built with Kotlin that loads streaming information from a remote JSON API and opens the stream in a dedicated playback screen. The project uses Android Leanback support and is configured for Android TV devices.

## Features

- **Android TV support** with the Leanback launcher category and TV-specific app banner.
- **Remote stream configuration** fetched from `http://radiohoster.com/json/tvapp.json`.
- **Dedicated playback flow** that passes the selected stream information to `PlaybackActivity`.
- **Network connectivity monitoring** for Wi-Fi and cellular connections.
- **Lifecycle-aware API loading** using Kotlin coroutines, ViewModel, and LiveData.
- **Dependency injection** with Dagger Hilt.
- **Networking** with Retrofit, OkHttp, and Gson.
- **Image loading** with Glide.
- **API result handling** through a custom Retrofit call adapter and result wrappers.

## Tech Stack

| Technology | Purpose |
| --- | --- |
| Kotlin | Primary application language |
| Android SDK | Native Android application |
| Android Leanback | Android TV support |
| AndroidX Lifecycle | ViewModel and LiveData |
| Kotlin Coroutines | Asynchronous API operations |
| Retrofit | REST API communication |
| OkHttp | HTTP client and logging |
| Gson | JSON serialization |
| Dagger Hilt | Dependency injection |
| Glide | Image loading |
| Material Components | Android UI components |

## Architecture

The project separates API communication, repository access, dependency injection, and UI coordination.

```text
app/src/main/java/com/app/radiotv/
├── di/
│   ├── ApiModule.kt
│   └── AppBindingModule.kt
├── remote/
│   ├── ApiService.kt
│   ├── apiresult/
│   ├── repo/
│   ├── request/
│   └── response/
├── utils/
│   ├── ApiResultExtensions.kt
│   ├── NetworkUtil.kt
│   ├── PromptUtils.kt
│   ├── Urls.kt
│   └── result/
├── viewmodel/
│   └── MainViewModel.kt
├── MainActivity.kt
├── PlaybackActivity.kt
├── PlaybackVideoFragment.kt
├── BrowseErrorActivity.kt
├── ErrorFragment.kt
├── Movie.kt
├── MyDialogFragment.kt
└── RadioTvApp.kt
```

### Stream loading flow

1. `MainActivity` initializes the main screen and observes the ViewModel's stream response.
2. `MainViewModel` calls the repository from an IO coroutine.
3. `ApiRepository` requests the stream configuration through `ApiService`.
4. On a successful response, the app creates a `Movie` object containing the stream information.
5. The app opens `PlaybackActivity` to handle playback.

## API

The app currently requests its stream configuration from:

```http
GET http://radiohoster.com/json/tvapp.json
```

The Retrofit service exposes this request as `ApiService.getStream()`. The response is mapped to the `TvAppResponse` model.

> The API host and response format are configured in the source code. Ensure the endpoint is reachable and returns the expected JSON structure when running the app.

## Requirements

- Android Studio
- JDK 8-compatible project toolchain
- Android SDK 34
- Android TV emulator or a compatible Android TV device
- Internet access

The app module currently specifies:

- **Minimum SDK:** 21
- **Target SDK:** 34
- **Compile SDK:** 34
- **Application ID:** `com.app.radiotv`
- **Version:** `1.0`

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/cool0jiten/TVApp.git
cd TVApp
```

### 2. Open in Android Studio

Open the cloned project folder in Android Studio and allow Gradle to sync.

### 3. Build the application

On macOS/Linux:

```bash
./gradlew assembleDebug
```

On Windows:

```bat
gradlew.bat assembleDebug
```

### 4. Run on Android TV

Launch the app on an Android TV emulator or physical Android TV device. The application declares the `LEANBACK_LAUNCHER` category and is configured for landscape orientation.

## Configuration

The base API URL is defined in:

```text
app/src/main/java/com/app/radiotv/utils/Urls.kt
```

Update `BASE_DEV` if you need to point the application to a different API host. The stream endpoint is declared in `remote/ApiService.kt`.

## Notes

- A working internet connection is required to retrieve stream configuration.
- The repository contains a custom API result/call-adapter implementation for handling successful responses and failures.
- The current `MainViewModel.handleApiFailure()` implementation is empty, so production deployments should add suitable error reporting and retry behavior.
- Verify that the configured stream URL and any associated content are authorized for distribution and playback.

## License

No license file is currently included in this repository. Unless a license is added, the source code remains subject to the repository owner's rights and should not be assumed to be available for reuse or redistribution.
