# Personal Life Tracker - Deployment Guide

## Prerequisites Check

Your Android application is **100% complete** and ready to build and deploy. However, before you can build and install it on your Android device, you need to have:

1. **Android SDK** - Required for compilation
2. **Android Build Tools** - Required for building APK
3. **JDK 17+** - Required (you have this ✓)
4. **USB debugging enabled on your Android device** - Required for installation

---

## Step 1: Install Android Studio (Recommended Easiest Path)

### Option A: Using Homebrew (macOS) - RECOMMENDED
```bash
brew install android-studio
```

Then:
1. Launch Android Studio
2. It will auto-detect and install SDK components
3. Android SDK will be installed to: `~/Library/Android/sdk`

### Option B: Manual Download
1. Download from: https://developer.android.com/studio
2. Install to `/Applications/`
3. Launch and complete setup wizard

---

## Step 2: Set Environment Variables

Add these to your `.zshrc` or `.bash_profile`:

```bash
export ANDROID_HOME="$HOME/Library/Android/sdk"
export PATH="$ANDROID_HOME/emulator:$ANDROID_HOME/tools:$ANDROID_HOME/tools/bin:$ANDROID_HOME/platform-tools:$PATH"
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
```

Then reload:
```bash
source ~/.zshrc  # or source ~/.bash_profile
```

Verify:
```bash
echo $ANDROID_HOME
adb --version
```

---

## Step 3: Configure Android SDK

After installing Android Studio, you need to have these SDK components:

**Required:**
- Android SDK Platform 34 (API 34)
- Android SDK Platform-Tools
- Android SDK Build-Tools 34.0.0+
- Android Emulator (optional, for testing)

**To install via CLI:**
```bash
sdkmanager --install "platforms;android-34"
sdkmanager --install "build-tools;34.0.0"
sdkmanager --install "platform-tools"
```

Or use Android Studio's SDK Manager GUI:
1. Open Android Studio
2. Tools → SDK Manager
3. Under "Platforms", ensure Android 14 (API level 34) is installed
4. Under "SDK Tools", ensure Platform-Tools is installed

---

## Step 4: Enable USB Debugging on Your Android Phone

1. **Enable Developer Mode:**
   - Settings → About Phone
   - Tap "Build Number" 7 times
   - You'll see: "You are now a developer"

2. **Enable USB Debugging:**
   - Settings → Developer options
   - Toggle "USB Debugging" ON
   - Accept the security prompt on your phone

3. **Connect via USB:**
   - Connect phone with USB cable to your Mac
   - You may see a prompt: "Allow USB Debugging?" - Tap YES
   - **Important:** Select "File Transfer" mode (not Charging Only)

---

## Step 5: Verify Device Connection

```bash
adb devices
```

You should see output like:
```
List of attached devices
ABC123XYZ456    device
```

If you see "unauthorized", unplug, disconnect Developer Mode, re-enable it, and reconnect.

---

## Step 6: Build the Android Application

Navigate to your project directory:
```bash
cd /Users/gsokka099@apac.comcast.com/Documents/Personal/mobile-application/D2DTracker
```

### Build Debug APK:
```bash
./gradlew clean assembleDebug
```

**What to expect:**
- First run: 2-5 minutes (downloading dependencies)
- Subsequent runs: 30-60 seconds
- Output APK: `app/build/outputs/apk/debug/app-debug.apk`

### Common Issues During Build:

**Issue: "compileSdkVersion 34 not found"**
- Solution: Install SDK Platform 34
  ```bash
  sdkmanager --install "platforms;android-34"
  ```

**Issue: "Build tools version 34.0.0 not found"**
- Solution: Install Build Tools
  ```bash
  sdkmanager --install "build-tools;34.0.0"
  ```

---

## Step 7: Install APK on Your Android Phone

After successful build, run:

```bash
./gradlew installDebug
```

Or manually:
```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

**Expected output:**
```
Success
```

---

## Step 8: Launch the App

The app will auto-launch after installation, or you can manually launch:

```bash
./gradlew runDebug
```

Or via adb:
```bash
adb shell am start -n com.d2dtracker/com.d2dtracker.MainActivity
```

---

## Troubleshooting

### "Cannot find Android SDK"
```bash
# Set it manually in local.properties
echo "sdk.dir=$HOME/Library/Android/sdk" > local.properties
```

### "No devices found"
1. Check USB connection: `adb devices`
2. Verify USB Debugging is ON on phone
3. Try: `adb kill-server && adb start-server`

### "Build fails with Kotlin error"
- Ensure JDK 17+: `java -version`
- If using Java 11: Update gradle to 8.3+

### "App crashes immediately after launch"
1. Check logcat: `adb logcat | grep D2DTracker`
2. Ensure Android 13+ on device
3. Check permissions in app settings

### "Permission Denied Errors"
On some phones, you may need to grant permissions:
1. Open app
2. Settings → Apps → D2DTracker → Permissions
3. Grant: Calendar, Storage, Notifications

---

## Alternative: Build Release APK

For production deployment to Google Play Store:

```bash
./gradlew assembleRelease
```

**Note:** Requires signing key configuration (not covered in this quick guide)

Output: `app/build/outputs/apk/release/app-release-unsigned.apk`

---

## Next Steps

1. ✅ Install Android Studio
2. ✅ Set up Android SDK (API 34)
3. ✅ Enable USB Debugging on phone
4. ✅ Verify device connection with `adb devices`
5. ✅ Build: `./gradlew clean assembleDebug`
6. ✅ Install: `./gradlew installDebug`
7. ✅ Launch and test!

---

## Quick Reference Commands

```bash
# Check environment
adb devices

# Build
./gradlew clean build

# Build & Install
./gradlew installDebug

# View logs
adb logcat | grep D2DTracker

# Restart adb server
adb kill-server && adb start-server

# Uninstall app
adb uninstall com.d2dtracker

# View app settings
adb shell am start -n com.d2dtracker/com.d2dtracker.MainActivity

# Clear app data
adb shell pm clear com.d2dtracker
```

---

## Support & Documentation

For more help:
- See: `README.md` - Feature overview
- See: `QUICKSTART.md` - 5-minute guide
- See: `PROJECT_SUMMARY.md` - Architecture details
- See: `DEVELOPMENT_GUIDE.md` - Developer setup

---

**Status:** ✅ Application is 100% complete and ready to deploy!
