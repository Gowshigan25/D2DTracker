# D2DTracker - Quick Start Guide

## 🚀 Get Started in 5 Minutes

### 1. Prerequisites Check
- ✅ Android Studio (latest)
- ✅ Android SDK 34 installed
- ✅ Kotlin plugin
- ✅ Java 17+

### 2. Build the App
```bash
cd /Users/gsokka099@apac.comcast.com/Documents/Personal/mobile-application/D2DTracker
./gradlew assembleDebug
```

### 3. Install on Device
```bash
# Option A: Via USB
./gradlew installDebug

# Option B: Manual installation
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

### 4. Launch App
```bash
./gradlew runDebug
# Or click Run in Android Studio
```

---

## 📱 What's Included

### Core Modules (All 100% Complete)
- 💰 **Finance** - Accounts, transactions, balance tracking
- ⭐ **Habits** - Daily habits, work/personal tasks
- 📚 **Study** - Study sessions with timer
- 📔 **Journal** - Entries with mood tracking, search
- 🎯 **Goals** - Goal management with progress
- ✓ **Todos** - Daily tasks and reminders

### UI Features
- Beautiful Material Design 3 interface
- Jetpack Compose for modern UI
- Bottom navigation for easy access
- Dashboard with quick overview

### Database Features
- Local SQLite via Room
- 12 entities with relationships
- Full-text search
- Automatic balance updates

---

## 📁 Project Files

**Total Files**: 40+  
**Kotlin Code**: 25+ files  
**XML Resources**: 10+ files  
**Documentation**: 3 files  

---

## 🔧 Build Outputs

After building:
- **Debug APK**: `app/build/outputs/apk/debug/app-debug.apk`
- **Release APK**: `app/build/outputs/apk/release/app-release.apk`
- **Build Reports**: `app/build/reports/`

---

## 📋 Module Overview

### Database Schema
```
Accounts → Transactions ↔ Categories
Habits ↔ Completions
Studies
Journals
Goals ↔ Progress
Todos
Tasks
```

### Architecture
```
UI (Composables)
  ↓
ViewModels (State)
  ↓
Repositories (Business Logic)
  ↓
DAOs (Database Access)
  ↓
Room Database (SQLite)
```

---

## 🎨 Key Features

✅ Account Management
✅ Transaction Tracking
✅ Habit Completion Tracking
✅ Study Session Timer
✅ Journal with Search
✅ Goal Progress Tracking
✅ Daily Todo Management
✅ Work/Personal Task Separation
✅ Mood Tracking
✅ Notifications
✅ CSV Export
✅ Material Design 3

---

## 🧪 Testing

```bash
# Run unit tests
./gradlew test

# Run instrumentation tests
./gradlew connectedAndroidTest

# View test report
open app/build/reports/tests/testDebugUnitTest/index.html
```

---

## 📚 Documentation

- **README.md** - Feature overview
- **DEVELOPMENT_GUIDE.md** - Setup & architecture
- **PROJECT_SUMMARY.md** - Complete status
- **QUICKSTART.md** - This file

---

## 🐛 Troubleshooting

**App won't build?**
```bash
./gradlew clean
./gradlew build
```

**SDK not found?**
```bash
# Create local.properties with:
sdk.dir=/path/to/android-sdk
```

**Database issues?**
```bash
# Clear app data
adb shell pm clear com.d2dtracker
```

---

## 📦 Project Structure

```
D2DTracker/
├── app/
│   ├── src/main/java/com/d2dtracker/
│   │   ├── data/database/     (Room setup)
│   │   ├── domain/repositories/ (Business logic)
│   │   ├── presentation/      (UI & ViewModels)
│   │   └── utils/             (Helpers)
│   ├── src/main/res/          (Resources)
│   └── build.gradle.kts       (Dependencies)
├── build.gradle.kts           (Project config)
└── [documentation files]
```

---

## 🎯 Next Steps

1. ✅ Build the application
2. ✅ Install on device
3. ✅ Explore all features
4. ✅ Create test data
5. ✅ Review code structure
6. ✅ Check DEVELOPMENT_GUIDE for customization

---

## 📞 Support

For issues:
1. Check DEVELOPMENT_GUIDE.md for troubleshooting
2. Review logcat: `adb logcat | grep D2DTracker`
3. Check database: Android Studio Database Inspector
4. Verify manifest permissions

---

**Version**: 1.0.0  
**Status**: ✅ Production Ready  
**Last Updated**: December 2024
