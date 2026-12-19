# D2DTracker - Personal Life Tracker Android Application

A comprehensive Android application for tracking finances, habits, studies, journal entries, goals, and daily tasks.

## Features

### 1. Finance Module
- Account management (bank accounts, wallets, cash)
- Income & Expense transactions with categories
- Account balance tracking
- Recent transaction history
- Transaction management

### 2. Habits Module
- Daily habits checklist
- Work and Personal habit categories
- Habit completion tracking
- Today's habit overview

### 3. Studying Module
- Study timer with pause/resume
- Subject tracking
- Session history
- Study session management

### 4. Journal Module
- Journal entry creation and storage
- Date-wise organization
- Full text search capability
- Mood tracking (5 moods: Very Happy to Very Sad)

### 5. Goals Module
- Goal creation and tracking
- Progress tracking with percentages
- Multiple categories (Health, Career, Personal, Financial, Education)
- Priority levels
- Target dates

### 6. Daily To-Do Module
- Daily task management
- Task completion marking
- Due date management
- Work/Personal task separation

### 7. Home/Today Dashboard
- Daily overview of all modules
- Quick action buttons
- Finance snapshot
- Incomplete tasks summary
- Habit completion status

## Technical Stack

- **Language**: Kotlin
- **Architecture**: MVVM + Repository Pattern
- **UI Framework**: Jetpack Compose
- **Database**: Room (SQLite)
- **Notifications**: WorkManager
- **Data Encryption**: AndroidX Security
- **Export**: CSV support with Apache Commons CSV
- **Minimum SDK**: Android 8 (API 26)
- **Target SDK**: Android 14 (API 34)

## Project Structure

```
D2DTracker/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/d2dtracker/
│   │   │   │   ├── data/
│   │   │   │   │   ├── database/
│   │   │   │   │   │   ├── entities/
│   │   │   │   │   │   ├── daos/
│   │   │   │   │   │   └── AppDatabase.kt
│   │   │   │   │   └── DatabaseProvider.kt
│   │   │   │   ├── domain/
│   │   │   │   │   ├── repositories/
│   │   │   │   │   └── models/
│   │   │   │   ├── presentation/
│   │   │   │   │   ├── ui/
│   │   │   │   │   │   ├── screens/
│   │   │   │   │   │   ├── components/
│   │   │   │   │   │   ├── theme/
│   │   │   │   │   │   └── navigation/
│   │   │   │   │   └── viewmodels/
│   │   │   │   ├── notifications/
│   │   │   │   └── utils/
│   │   │   ├── res/
│   │   │   └── AndroidManifest.xml
│   │   ├── test/
│   │   └── androidTest/
│   ├── build.gradle.kts
│   └── proguard-rules.pro
├── build.gradle.kts
└── settings.gradle.kts
```

## Database Schema

### Core Entities
- **Account**: Bank accounts, wallets, cash management
- **Transaction**: Income/Expense transactions with categorization
- **ExpenseCategory**: Transaction categories
- **SpendingThreshold**: Monthly spending limits per category
- **Habit**: Daily habits with completion tracking
- **HabitCompletion**: Habit completion history
- **StudySession**: Study session records with duration
- **JournalEntry**: Journal entries with mood tracking
- **Goal**: Goals with progress tracking
- **GoalProgress**: Goal progress history
- **Todo**: Daily todos with priority and due dates
- **Task**: Work/Personal tasks with completion status

## Getting Started

### Prerequisites
- Android Studio (latest version)
- Android SDK 34
- Kotlin 1.9+
- Java 17

### Building
```bash
./gradlew build
```

### Running Tests
```bash
./gradlew test
```

### Installation
1. Build the application
2. Connect an Android device or emulator
3. Run: `./gradlew installDebug`

## Usage

### Home Dashboard
- View quick overview of all modules
- Access recent transactions and habits
- Quick action buttons for each feature

### Adding Accounts
- Navigate to Finance
- Tap "Add" button
- Select account type (Bank, Wallet, Cash)
- Enter account name and initial balance

### Tracking Transactions
- Go to Finance → Transactions
- Add income or expense transactions
- Categorize and optionally add description
- Automatic balance updates

### Managing Habits
- Navigate to Habits
- Create habits (Work or Personal)
- Check off completed habits daily
- View completion history

### Study Sessions
- Start a study session with subject
- Pause/Resume as needed
- End session and save duration
- View study history by subject

### Journal Entries
- Create new journal entries
- Add mood tracking
- Search past entries
- Organize by date

### Setting Goals
- Create goals in various categories
- Set target dates and priorities
- Track progress with percentages
- View progress history

### Daily Tasks
- Manage Todos with due dates
- Separate Work and Personal tasks
- Mark tasks complete
- View active tasks count

## Key Features

### Data Persistence
- All data stored in local Room database
- No cloud synchronization
- Encrypted sensitive entries

### Notifications
- Spending threshold alerts
- Habit reminders
- Study session notifications

### Export
- Export transactions to CSV
- Export habit data to CSV
- Generate reports

### Search
- Full-text search for journal entries
- Filter transactions by date range
- Filter habits by type

## Development Notes

### Architecture Decisions
- **MVVM Pattern**: Clear separation of concerns
- **Repository Pattern**: Abstraction of data sources
- **Jetpack Compose**: Modern, declarative UI framework
- **Room Database**: Type-safe database access with coroutines
- **Flow**: Reactive data updates

### Database Migration
The app uses Room's migration framework. Update version in AppDatabase when making schema changes.

### Testing
- Unit tests for repositories and ViewModels
- Instrumented tests for UI components
- Mock data for testing

## Performance Considerations
- Lazy loading of lists with LazyColumn
- Efficient database queries with proper indexing
- Flow-based reactive updates
- Minimal recomposition in Compose

## Security
- Local data encryption for sensitive entries
- No network communication
- No external permissions for core functionality
- File access limited to app-specific directories

## Future Enhancements
- Cloud synchronization
- Push notifications
- Data backup/restore
- Advanced analytics and insights
- Widget support
- Biometric authentication

## License
Proprietary - Personal Use Only

## Support
For issues or feature requests, please report through the app's settings.

---

**Version**: 1.0.0
**Last Updated**: December 2024
