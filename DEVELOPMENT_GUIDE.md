# D2DTracker Development Guide

## Project Setup & Build Instructions

### Prerequisites
- Android Studio (latest 2024 version recommended)
- Android SDK 34 installed
- Android 8.0+ device or emulator for testing
- Kotlin plugin (auto-installed with Android Studio)

### Initial Setup

1. **Clone/Navigate to project**
   ```bash
   cd /Users/gsokka099@apac.comcast.com/Documents/Personal/mobile-application/D2DTracker
   ```

2. **Configure Android SDK** (if needed)
   - Create `local.properties` file in project root:
   ```
   sdk.dir=/path/to/your/android/sdk
   ```

3. **Sync Gradle**
   - Open Android Studio
   - File → Sync Now (or click "Sync Now" if prompted)

### Building the Application

#### From Command Line
```bash
# Debug build
./gradlew assembleDebug

# Release build
./gradlew assembleRelease

# Build and install to device
./gradlew installDebug

# Run all tests
./gradlew test
```

#### From Android Studio
1. Build → Build Bundle(s)/APK(s) → Build APK(s)
2. Build → Run → Run 'app'

### Project Structure Overview

```
D2DTracker/
├── app/
│   ├── src/main/
│   │   ├── java/com/d2dtracker/
│   │   │   ├── data/              # Data layer (database, repositories)
│   │   │   ├── domain/            # Domain layer (business logic)
│   │   │   ├── presentation/      # Presentation layer (UI, ViewModels)
│   │   │   ├── notifications/     # Notification management
│   │   │   ├── utils/             # Utility classes
│   │   │   ├── MainActivity.kt    # Entry point
│   │   │   └── D2DTrackerApplication.kt  # App configuration
│   │   ├── res/                   # Resources (layouts, strings, etc)
│   │   └── AndroidManifest.xml    # App manifest
│   └── build.gradle.kts           # App-level dependencies
├── build.gradle.kts               # Project-level build config
└── settings.gradle.kts            # Project settings

Data Layer Structure (data/):
├── database/
│   ├── entities/           # Room entity definitions
│   ├── daos/              # Data Access Objects
│   ├── AppDatabase.kt     # Room database instance
│   └── converters/        # Type converters for Room
└── DatabaseProvider.kt    # Database singleton

Domain Layer (domain/):
├── repositories/          # Repository implementations
├── usecases/             # Business logic (optional)
└── models/               # Domain models

Presentation Layer (presentation/):
├── ui/
│   ├── screens/          # UI screens (Jetpack Compose)
│   ├── components/       # Reusable UI components
│   ├── theme/            # App theme and styling
│   └── navigation/       # Navigation configuration
└── viewmodels/           # ViewModel classes
```

## Architecture Overview

### MVVM + Repository Pattern

**ViewModel** → **Repository** → **DAO** → **Database**

```
   UI (Composable)
        ↓
   ViewModel
   - Manages UI state
   - Handles user interactions
   - Provides LiveData/StateFlow
        ↓
   Repository
   - Abstracts data sources
   - Handles data transformations
   - Implements business logic
        ↓
   DAO (Data Access Object)
   - Direct database queries
   - Type-safe access
        ↓
   Room Database
   - SQLite database
   - Coroutines support
```

## Database Schema

### Core Tables and Relationships

```sql
-- Finance Module
accounts (id, name, type, balance, currency, createdAtMs, isActive)
transactions (id, accountId, amount, type, category, description, 
              dateMs, timestampMs, isNecessary, tags)
expense_categories (id, name, emoji, colorHex, isActive)
spending_thresholds (id, categoryId, monthlyLimit, notifyAtPercent, isActive)

-- Habits Module
habits (id, name, description, type, frequency, emoji, colorHex, createdAtMs, isActive)
habit_completions (id, habitId, completedDateMs, completedAtMs)

-- Study Module
study_sessions (id, subject, durationMinutes, startTimeMs, endTimeMs, 
                notes, isPaused, pausedDurationMinutes)

-- Journal Module
journal_entries (id, dateMs, title, content, mood, createdAtMs, updatedAtMs, tags)

-- Goals Module
goals (id, title, description, category, targetDateMs, createdAtMs, status, priority)
goal_progress (id, goalId, progressPercent, notes, updatedAtMs)

-- Tasks Module
todos (id, title, description, dueDateMs, priority, isCompleted, 
       completedAtMs, createdAtMs, tags)
tasks (id, title, type, isCompleted, dueDateMs, createdAtMs)
```

## Adding New Features

### Adding a New Module

1. **Create Entity** (data/database/entities/)
   ```kotlin
   @Entity(tableName = "new_table")
   data class NewEntity(
       @PrimaryKey(autoGenerate = true)
       val id: Long = 0,
       val name: String
   )
   ```

2. **Create DAO** (data/database/daos/)
   ```kotlin
   @Dao
   interface NewEntityDao {
       @Insert
       suspend fun insert(entity: NewEntity)
       
       @Query("SELECT * FROM new_table")
       fun getAll(): Flow<List<NewEntity>>
   }
   ```

3. **Update Database** (data/database/AppDatabase.kt)
   - Add entity to @Database annotation
   - Increment version number
   - Add abstract fun for new DAO

4. **Create Repository** (domain/repositories/)
   ```kotlin
   class NewRepository(private val dao: NewEntityDao) {
       fun getAll() = dao.getAll()
       suspend fun add(entity: NewEntity) = dao.insert(entity)
   }
   ```

5. **Create ViewModel** (presentation/viewmodels/)
   ```kotlin
   class NewViewModel(private val repository: NewRepository) : ViewModel() {
       private val _uiState = MutableStateFlow(NewUiState())
       val uiState: StateFlow<NewUiState> = _uiState.asStateFlow()
       
       init { loadData() }
       
       private fun loadData() {
           viewModelScope.launch {
               repository.getAll().collect { items ->
                   _uiState.value = _uiState.value.copy(items = items)
               }
           }
       }
   }
   ```

6. **Create Screen** (presentation/ui/screens/)
   ```kotlin
   @Composable
   fun NewScreen(viewModel: NewViewModel) {
       val uiState by viewModel.uiState.collectAsState()
       // Build UI with Compose
   }
   ```

7. **Add Navigation** (presentation/ui/navigation/Navigation.kt)
   - Add new route in NavScreen sealed class
   - Add navigation bar item
   - Add composable in NavHost

## Testing

### Unit Testing

Place tests in `app/src/test/`:

```kotlin
class NewRepositoryTest {
    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()
    
    private lateinit var repository: NewRepository
    private lateinit var dao: FakeNewDao
    
    @Before
    fun setup() {
        dao = FakeNewDao()
        repository = NewRepository(dao)
    }
    
    @Test
    fun testGetAll() = runTest {
        // Test logic
    }
}
```

### Instrumentation Testing

Place tests in `app/src/androidTest/`:

```kotlin
@RunWith(AndroidJUnit4::class)
class NewScreenTest {
    @get:Rule
    val composeTestRule = createComposeRule()
    
    @Test
    fun testScreenLoads() {
        composeTestRule.setContent {
            NewScreen(viewModel)
        }
        // Assert UI elements
    }
}
```

### Running Tests

```bash
# Unit tests
./gradlew test

# Instrumentation tests
./gradlew connectedAndroidTest

# Specific test
./gradlew test -Dtest=TestClass
```

## Code Style Guidelines

### Naming Conventions
- **Classes**: PascalCase (UserViewModel, MainActivity)
- **Functions**: camelCase (getUserData, loadAccounts)
- **Constants**: UPPER_SNAKE_CASE (MAX_ITEMS, DEFAULT_TIMEOUT)
- **Files**: Match class name

### Kotlin Style
- Use `val` by default, `var` only when needed
- Use scope functions: `apply`, `let`, `run`, `with`
- Prefer extension functions
- Use data classes for models

### Compose Best Practices
- Keep composables pure and stateless
- Use rememberUpdatedState for external state
- Extract complex UI into separate composables
- Use LazyColumn/LazyRow for large lists

### Database Best Practices
- Use Flow for reactive updates
- Avoid blocking database calls
- Index frequently queried columns
- Use prepared statements (via DAOs)

## Performance Optimization

### Database Performance
- Create indexes for frequently queried columns
- Use pagination for large datasets
- Batch database operations

### UI Performance
- Use `LazyColumn` instead of `Column` for large lists
- Implement key parameter in list items
- Avoid recomposition of static elements

### Memory Management
- Clear unused resources
- Use `WeakReference` for large objects
- Implement proper ViewModel lifecycle

## Debugging

### Android Studio Debugger
1. Set breakpoints by clicking line number
2. Run → Debug 'app'
3. Step through code with F10/F11
4. Inspect variables in Variables pane

### Database Inspection
```bash
# Database Inspector in Android Studio
View → Tool Windows → Database Inspector

# Or via adb
adb shell
run-as com.d2dtracker
sqlite3 databases/d2dtracker_db
```

### Logging
```kotlin
// Use Log class
import android.util.Log

Log.d("TAG", "Debug message")
Log.e("TAG", "Error", exception)
```

## Common Issues & Solutions

### Issue: Gradle Sync Failed
**Solution**: 
- Delete `.gradle` folder
- Run `./gradlew clean`
- Sync again

### Issue: Database Migration Error
**Solution**:
- Increment database version
- Add migration or clear app data
- Ensure schema matches entity definitions

### Issue: Compose Recomposition Loop
**Solution**:
- Check for state mutations
- Use `remember` for state
- Use `LaunchedEffect` for side effects

## Deployment

### Building for Release
```bash
./gradlew assembleRelease
```

### Signing APK
1. Create keystore:
   ```bash
   keytool -genkey -v -keystore release.keystore -keyalg RSA -keysize 2048 -validity 10000
   ```

2. Add to build.gradle:
   ```kotlin
   signingConfigs {
       release {
           storeFile = file("../release.keystore")
           storePassword = "password"
           keyAlias = "alias"
           keyPassword = "password"
       }
   }
   ```

3. Build signed APK:
   ```bash
   ./gradlew assembleRelease
   ```

## Useful Tools & Commands

```bash
# Clean build
./gradlew clean build

# Run specific test
./gradlew test -Dtest=TestClassName

# Generate debug APK
./gradlew assembleDebug

# Get APK location
./gradlew assembleDebug -DshowDebugOutput
# Output: app/build/outputs/apk/debug/app-debug.apk

# Install to device
adb install -r app/build/outputs/apk/debug/app-debug.apk

# View logs
adb logcat | grep "D2DTracker"

# Clear app data
adb shell pm clear com.d2dtracker
```

## Git Workflow

```bash
# Create feature branch
git checkout -b feature/module-name

# Make changes and commit
git add .
git commit -m "feat: add new feature"

# Push and create PR
git push origin feature/module-name
```

## Resources & Documentation

- [Android Documentation](https://developer.android.com/)
- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Room Database](https://developer.android.com/training/data-storage/room)
- [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html)
- [MVVM Architecture](https://developer.android.com/codelabs/basic-android-kotlin-compose-training-understand-architecture)

---

**Last Updated**: December 2024
**Version**: 1.0.0
