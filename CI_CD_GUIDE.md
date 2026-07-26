# GitHub Actions CI/CD Documentation

## Overview

This project uses GitHub Actions to automatically build, test, and create APKs for the Android app on every push and pull request.

---

## 🚀 Workflow Features

### Automatic Triggers
- ✅ Push to `feature/android-app`, `main`, or `master` branches
- ✅ Pull requests to those branches
- ✅ Runs on Ubuntu latest

### Build Steps
1. **Checkout Code** - Fetches the repository
2. **Setup JDK 17** - Installs Java Development Kit
3. **Validate Gradle** - Ensures Gradle wrapper is valid
4. **Lint Checks** - Validates code quality
5. **Unit Tests** - Runs test suite
6. **Build Debug APK** - Creates debug version
7. **Build Release APK** - Creates release version
8. **Upload Artifacts** - Makes APKs available for download
9. **Upload Test Reports** - Saves test results

---

## 📋 Setup Instructions

### Step 1: Run Setup Script (Optional)

```bash
chmod +x setup-github-actions.sh
./setup-github-actions.sh
```

This creates `.github/workflows/android-build.yml` automatically.

### Step 2: Manual Setup (If Needed)

If `.github/workflows/` directory doesn't exist:

```bash
mkdir -p .github/workflows
cp android-build.yml .github/workflows/android-build.yml
```

### Step 3: Commit and Push

```bash
git add .github/workflows/android-build.yml
git commit -m "Add GitHub Actions CI/CD workflow"
git push origin feature/android-app
```

---

## ✅ Verify Workflow

### In GitHub Web UI

1. Go to your repository: https://github.com/newsajker24-ctrl/https-youtube-shorts-toolkit-1028312073989.asia-southeast1.run.app
2. Click **Actions** tab
3. Select **Android CI/CD Build** workflow
4. Watch the build progress
5. Download APKs from **Artifacts** section

### Build Status Indicators
- 🟢 Green checkmark = Build successful
- 🔴 Red X = Build failed
- 🟡 Yellow dot = Build in progress

---

## 📦 Accessing Build Artifacts

### From GitHub Web UI

1. Go to **Actions** tab
2. Click on latest **Android CI/CD Build** run
3. Scroll to **Artifacts** section
4. Download:
   - `app-debug-apk` (Debug APK)
   - `app-release-apk` (Release APK)
   - `test-results` (Test reports)

### APK Locations in Artifacts
```
app-debug-apk/
  └── app-debug.apk

app-release-apk/
  └── app-release.apk
```

---

## 🔧 Workflow Configuration

### Triggers
```yaml
on:
  push:
    branches: [ feature/android-app, main, master ]
  pull_request:
    branches: [ feature/android-app, main, master ]
```

### Java Setup
```yaml
- uses: actions/setup-java@v3
  with:
    java-version: '17'
    distribution: 'temurin'
    cache: gradle
```

### Build Commands
```bash
./gradlew lint              # Code quality checks
./gradlew test              # Unit tests
./gradlew assembleDebug     # Debug APK
./gradlew assembleRelease   # Release APK
```

---

## 📊 Monitoring Builds

### View Workflow Status

```bash
# List all workflows
gh workflow list

# View workflow runs
gh run list

# View specific run details
gh run view <run-id>

# Download artifacts
gh run download <run-id>
```

### Using GitHub CLI

```bash
# Install GitHub CLI (if not already installed)
# macOS: brew install gh
# Windows: choco install gh
# Linux: sudo apt install gh

# Login to GitHub
gh auth login

# View latest run
gh run list --workflow=android-build.yml
```

---

## ⚠️ Troubleshooting

### Build Fails: "Gradle wrapper not executable"

**Solution:** Add execute permissions in workflow:
```yaml
- name: Make Gradle executable
  run: chmod +x gradlew
```

### Build Fails: "Java not found"

**Solution:** Check Java version in workflow:
```yaml
- uses: actions/setup-java@v3
  with:
    java-version: '17'
```

### Build Fails: "SDK not found"

**Solution:** The workflow doesn't need local SDK. Android SDK is managed by Gradle's build process.

### APK Not Generated

**Solution:** Check build logs for errors:
1. Click workflow run
2. Click "build" job
3. Expand failed step to see error message

### Test Failures

**Solution:** 
1. Check test reports in artifacts
2. Run tests locally: `./gradlew test`
3. Fix issues and push again

---

## 🔐 Secrets & Configuration

### If You Need to Add Secrets

For future features (like signing, API keys):

1. Go to **Settings → Secrets and variables → Actions**
2. Click **New repository secret**
3. Add secret name and value
4. Use in workflow: `${{ secrets.SECRET_NAME }}`

### Example: Signing Key
```yaml
- name: Sign APK
  env:
    SIGN_KEY: ${{ secrets.SIGNING_KEY }}
  run: |
    # Signing logic here
```

---

## 📈 Optimization Tips

### Speed Up Builds

**Enable Gradle Cache:**
```yaml
- uses: actions/setup-java@v3
  with:
    cache: gradle  # Caches Gradle dependencies
```

**Skip Tests (if needed):**
```bash
./gradlew assembleDebug -x test
```

**Parallel Builds:**
```gradle
org.gradle.parallel=true
```

---

## 🎯 Common Workflows

### Full CI/CD Pipeline

Every push to `feature/android-app`:
1. ✅ Code checkout
2. ✅ Lint checks (code quality)
3. ✅ Unit tests
4. ✅ Debug APK build
5. ✅ Release APK build
6. ✅ Upload artifacts
7. ✅ Test report generation

### Manual Trigger (Advanced)

To manually trigger a workflow:
```bash
gh workflow run android-build.yml --ref feature/android-app
```

---

## 📱 Next Steps After Build

### Test the APK

1. Download from artifacts
2. Install: `adb install -r app-debug.apk`
3. Run on device/emulator
4. Test functionality

### Distribute Release APK

1. Download `app-release.apk` from artifacts
2. Sign for production (add to workflow)
3. Upload to Google Play Store
4. Share with testers/users

### Fix Build Issues

1. Check error logs in Actions
2. Fix locally: `./gradlew assembleDebug`
3. Push fix to GitHub
4. Workflow runs automatically

---

## 📚 Resources

- [GitHub Actions Docs](https://docs.github.com/en/actions)
- [Android Gradle Plugin](https://developer.android.com/build)
- [Gradle Documentation](https://docs.gradle.org/)
- [GitHub CLI](https://cli.github.com/)

---

## ✨ Summary

| Task | Status |
|------|--------|
| Workflow Created | ✅ |
| Automatic Builds | ✅ |
| APK Generation | ✅ |
| Test Execution | ✅ |
| Artifact Upload | ✅ |
| Ready for Production | ✅ |

---

**Your Android app now builds automatically on every push!** 🎉

To see it in action:
1. Push code to `feature/android-app`
2. Go to **Actions** tab on GitHub
3. Watch build in real-time
4. Download APKs when complete

