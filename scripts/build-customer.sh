#!/bin/bash
set -e
echo "Starting Customer App Build..."
if [ ! -f "./gradlew" ]; then
    echo "Gradle wrapper not found. Trying to generate it..."
    gradle wrapper
fi
./gradlew :customer-app:app:assembleDebug
echo "Build complete. APK is in customer-app/app/build/outputs/apk/debug/"
