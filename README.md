# HamAman (هم‌امان)

HamAman is an Android application designed for recording and managing safety incidents and near-misses. Built with modern Android development practices, this app enables organizations to proactively track safety events, assess risks, and improve workplace safety.

## Features

- **Incident & Near-Miss Reporting**: Easily log safety incidents or near-misses with detailed descriptions, locations, and timestamps.
- **Risk Assessment**: Categorize events by risk levels (Low, Medium, High, Critical) to prioritize responses.
- **Status Tracking**: Monitor the progress of incident resolution (Open, In Progress, Closed).
- **Dashboard**: View quick statistics and risk distribution of all recorded events.
- **Offline-First**: Data is stored locally using Room persistence library, ensuring availability without constant internet access.

## Technology Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose (Material 3)
- **Architecture**: MVVM (Model-View-ViewModel)
- **Database**: Room
- **Navigation**: Compose Navigation
- **Dependency Injection**: Manual DI via Application class
- **Asynchronous Operations**: Kotlin Coroutines & Flows

## Project Structure

- `app/src/main/java/com/hamaman/app/data`: Data layer including Room database, entities, DAOs, and repository.
- `app/src/main/java/com/hamaman/app/ui`: UI layer containing Compose screens and theme definitions.
- `app/src/main/java/com/hamaman/app/viewmodel`: ViewModels handling UI logic and data observation.
- `app/src/main/java/com/hamaman/app/navigation`: Navigation graph setup.

## Getting Started

### Prerequisites

- Android Studio Ladybug or newer
- JDK 17 or higher

### Installation

1. Clone the repository to your local machine.
2. Open Android Studio and select "Open an Existing Project".
3. Navigate to the `HamAman` directory and select it.
4. Let Gradle sync complete.
5. Run the app on an emulator or a physical Android device.

## License

This project is created for demonstration purposes.
