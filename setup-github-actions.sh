#!/bin/bash

# Setup GitHub Actions CI/CD for Android App
# This script configures the GitHub Actions workflow

echo "================================"
echo "GitHub Actions CI/CD Setup"
echo "================================"
echo ""

# Check if .github/workflows directory exists
if [ ! -d ".github/workflows" ]; then
    echo "Creating .github/workflows directory..."
    mkdir -p .github/workflows
fi

# Copy the workflow file
echo "Setting up Android CI/CD workflow..."
cp android-build.yml .github/workflows/android-build.yml

echo ""
echo "✓ GitHub Actions workflow configured"
echo ""
echo "Workflow Details:"
echo "- Triggers: push to feature/android-app, main, master"
echo "- Triggers: pull requests to feature/android-app, main, master"
echo "- Runs on: Ubuntu latest"
echo ""
echo "What it does:"
echo "1. Checks out code"
echo "2. Sets up JDK 17"
echo "3. Validates Gradle wrapper"
echo "4. Runs lint checks"
echo "5. Runs unit tests"
echo "6. Builds debug APK"
echo "7. Builds release APK"
echo "8. Uploads APKs as artifacts"
echo "9. Uploads test reports"
echo ""
echo "Next Steps:"
echo "1. Commit and push this change to GitHub"
echo "2. Go to GitHub repository Actions tab"
echo "3. Watch the build run automatically"
echo "4. Download APKs from artifact section"
echo ""
echo "================================"
