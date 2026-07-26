# Android App Build Instructions

Complete step-by-step guide to build the Android app locally.

## 📋 Prerequisites

Before you start, make sure you have:

- **Java Development Kit (JDK) 17+**
  ```bash
  java -version
  ```
  Should output Java 17 or higher

- **Android SDK**
  - API Level 34 (Android 14)
  - Build Tools 34.0.0+
  - Gradle 8.2+

- **Git** (for cloning)
  ```bash
  git --version
  ```

### Install Android SDK (if not already installed)

#### On macOS:
```bash
# Using Homebrew
brew install android-sdk
brew install openjdk@17
```

#### On Windows:
1. Download Android Studio from https://developer.android.com/studio
2. Run the installer
3. Select "Android SDK", "Android SDK Platform", "Android Virtual Device"

#### On Linux (Ubuntu/Debian):
```bash
sudo apt-get update
sudo apt-get install openjdk-17-jdk
sudo apt-get install android-sdk
```

---

## 🚀 Step-by-Step Build Process

### Step 1: Clone the Repository

```bash
# Clone the repository
git clone https://github.com/newsajker24-ctrl/https-youtube-shorts-toolkit-1028312073989.asia-southeast1.run.app.git

# Navigate to project directory
cd https-youtube-shorts-toolkit-1028312073989.asia-southeast1.run.app
```

### Step 2: Checkout the Android App Branch

```bash
# List all branches
git branch -a

# Switch to feature/android-app branch
git checkout feature/android-app

# Verify you're on the correct branch
git branch
```

### Step 3: Set Up Android SDK Path (if needed)

#### On macOS/Linux:
```bash
# Create local.properties file
echo "sdk.dir=${ANDROID_SDK_ROOT}" > local.properties

# Or manually set the path
echo "sdk.dir=/path/to/android/sdk" > local.properties
```

#### On Windows:
```bash
# Create local.properties
echo sdk.dir=C:\Users\YourUsername\AppData\Local\Android\Sdk > local.properties
```

**Common Android SDK Paths:**
- macOS: `~/Library/Android/sdk`
- Linux: `~/Android/Sdk`
- Windows: `C:\Users\YourUsername\AppData\Local\Android\Sdk`

### Step 4: Verify Gradle Setup

```bash
# Make gradlew executable (macOS/Linux)
chmod +x gradlew

# Verify Gradle wrapper
./gradlew --version
```

Expected output:
```
------------------------------------------------------------
Gradle 8.2
------------------------------------------------------------
```

### Step 5: Build the Debug APK

```bash
# Clean previous builds
./gradlew clean

# Build debug APK
./gradlew assembleDebug

# Expected output:
# BUILD SUCCESSFUL in XXXs
# APK location: app/build/outputs/apk/debug/app-debug.apk
```

⏱️ **Build Time**: Usually 2-5 minutes depending on machine specs

---

## 📦 Build Output Files

### Debug APK
```
app/build/outputs/apk/debug/app-debug.apk
```

### Release APK
```
app/build/outputs/apk/release/app-release.apk
```

### Build Report
```
app/build/reports/
```

---

## 🔨 Build Variants

### Build Debug APK
```bash
./gradlew assembleDebug
```
- Used for testing and development
- Debuggable
- Larger file size (~5-10 MB)

### Build Release APK
```bash
./gradlew assembleRelease
```
- Used for production
- Obfuscated code
- Optimized size (~2-5 MB)

### Build and Install on Device
```bash
# Install debug build on connected device
./gradlew installDebug

# Run the app immediately after install
./gradlew runDebug

# Install and run release build
./gradlew installRelease
```

---

## 📱 Install APK on Device

### Via ADB (Android Debug Bridge)

```bash
# Check connected devices
adb devices

# Install debug APK
adb install app/build/outputs/apk/debug/app-debug.apk

# Install with override
adb install -r app/build/outputs/apk/debug/app-debug.apk

# Uninstall app
adb uninstall com.example.myapp
```

### Via Android Studio

1. Open Android Studio
2. Connect your Android device (or start emulator)
3. Click "Run" (green play button)
4. Select device
5. App installs and runs automatically

---

## 🧪 Useful Commands

### Clean Build
```bash
./gradlew clean
```
Removes all build artifacts

### Build with Logs
```bash
./gradlew assembleDebug --info
```
Shows detailed build information

### Check Dependencies
```bash
./gradlew dependencies
```
Lists all project dependencies

### Run Unit Tests
```bash
./gradlew test
```
Executes test suite

### Run Instrumented Tests (on device)
```bash
./gradlew connectedAndroidTest
```

### Build Multiple APKs
```bash
./gradlew assemble
```
Builds all variants (debug + release)

### Check for Gradle Tasks
```bash
./gradlew tasks
```
Lists all available Gradle tasks

---

## ⚠️ Troubleshooting

### Issue: "Could not find com.android.tools.build:gradle"

**Solution:**
```bash
./gradlew clean
./gradlew build --refresh-dependencies
```

### Issue: "JAVA_HOME not set"

**macOS/Linux:**
```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
```

**Windows:**
```bash
set JAVA_HOME=C:\Program Files\Java\jdk-17
```

### Issue: "Gradle wrapper not found"

**Solution:**
```bash
git checkout feature/android-app
chmod +x gradlew  # macOS/Linux
./gradlew --version
```

### Issue: "SDK license not accepted"

**Solution:**
```bash
# For macOS/Linux
~/Library/Android/sdk/tools/bin/sdkmanager --licenses

# Accept all licenses by typing 'y'
```

### Issue: "Emulator/Device not recognized"

**Solution:**
```bash
# List connected devices
adb devices

# Restart ADB server
adb kill-server
adb start-server

# Check for USB debugging permission on device
```

### Issue: "Out of memory error during build"

**Solution:**
Add this to `gradle.properties`:
```properties
org.gradle.jvmargs=-Xmx4096m
```

---

## 📊 Build Performance Tips

### Speed Up Builds

1. **Increase Gradle Daemon Memory**
   ```bash
   # In gradle.properties
   org.gradle.jvmargs=-Xmx4096m -XX:MaxMetaspaceSize=1024m
   ```

2. **Use Gradle Parallel Builds**
   ```bash
   # In gradle.properties
   org.gradle.parallel=true
   org.gradle.workers.max=8
   ```

3. **Skip Tests During Development**
   ```bash
   ./gradlew assembleDebug -x test
   ```

4. **Incremental Builds**
   ```bash
   # Only rebuild changed modules
   ./gradlew assembleDebug --build-cache
   ```

---

## ✅ Verification Checklist

Before building, verify:

- [ ] Java 17+ installed: `java -version`
- [ ] Gradle installed: `./gradlew --version`
- [ ] Android SDK API 34 installed
- [ ] `local.properties` configured with SDK path
- [ ] `gradlew` executable: `chmod +x gradlew`
- [ ] All dependencies available: `./gradlew dependencies`

---

## 🎯 Next Steps After Build

### 1. Test the APK

```bash
# Install on device/emulator
adb install -r app/build/outputs/apk/debug/app-debug.apk

# Launch the app
adb shell am start -n com.example.myapp/.MainActivity

# View logs
adb logcat
```

### 2. Debug the App

```bash
# In Android Studio:
# Run → Debug 'app' or press Shift+F9
```

### 3. Create Release Build

```bash
# Generate release APK (requires signing key)
./gradlew assembleRelease

# Location: app/build/outputs/apk/release/app-release.apk
```

### 4. Share APK

Share the APK file from:
- Debug: `app/build/outputs/apk/debug/app-debug.apk`
- Release: `app/build/outputs/apk/release/app-release.apk`

---

## 🔑 Sign APK for Release

To create a signed release APK for distribution:

### Create Keystore

```bash
keytool -genkey -v -keystore release.keystore \
  -keyalg RSA -keysize 2048 -validity 10000 \
  -alias release-key
```

### Build Signed APK

Add to `build.gradle.kts`:
```kotlin
signingConfigs {
    create("release") {
        storeFile = file("release.keystore")
        storePassword = "your-password"
        keyAlias = "release-key"
        keyPassword = "your-password"
    }
}

buildTypes {
    release {
        signingConfig = signingConfigs.getByName("release")
    }
}
```

Then build:
```bash
./gradlew assembleRelease
```

---

## 📞 Support

If you encounter issues:

1. Check the [Troubleshooting](#troubleshooting) section
2. Review [Android Developer Docs](https://developer.android.com/docs)
3. Check [Gradle Documentation](https://docs.gradle.org/)
4. Open an issue on GitHub

---

## 📝 Example: Complete Build Session

```bash
# 1. Clone and navigate
git clone https://github.com/newsajker24-ctrl/https-youtube-shorts-toolkit-1028312073989.asia-southeast1.run.app.git
cd https-youtube-shorts-toolkit-1028312073989.asia-southeast1.run.app

# 2. Checkout branch
git checkout feature/android-app

# 3. Setup permissions
chmod +x gradlew

# 4. Configure SDK (if needed)
echo "sdk.dir=/path/to/android/sdk" > local.properties

# 5. Build debug APK
./gradlew clean assembleDebug

# 6. Install on device
adb install -r app/build/outputs/apk/debug/app-debug.apk

# 7. View logs
adb logcat
```

---

**Last Updated**: July 2024
**Gradle Version**: 8.2.0
**Target SDK**: 34 (Android 14)
**Min SDK**: 24 (Android 7.0)
