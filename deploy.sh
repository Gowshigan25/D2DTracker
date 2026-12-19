#!/bin/bash
# Personal Life Tracker - One-Command Deploy Script
# This script automates the entire deployment process

set -e

echo "🚀 Personal Life Tracker - Deployment Assistant"
echo "=============================================="
echo ""

PROJECT_DIR="/Users/gsokka099@apac.comcast.com/Documents/Personal/mobile-application/D2DTracker"
cd "$PROJECT_DIR"

# Colors
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
RED='\033[0;31m'
BLUE='\033[0;34m'
NC='\033[0m'

# Step 1: Check prerequisites
echo -e "${BLUE}Step 1: Checking prerequisites...${NC}"
echo ""

# Check Java
if ! command -v java &> /dev/null; then
    echo -e "${RED}❌ Java not found!${NC}"
    exit 1
fi
JAVA_VERSION=$(java -version 2>&1 | grep "version" | head -1)
echo -e "${GREEN}✓ Java: ${JAVA_VERSION}${NC}"

# Check Android SDK
if [ ! -d "$HOME/Library/Android/sdk" ]; then
    echo -e "${RED}❌ Android SDK not found!${NC}"
    echo ""
    echo "Please install Android Studio first:"
    echo "  brew install android-studio"
    echo ""
    echo "Then run this script again."
    exit 1
fi
echo -e "${GREEN}✓ Android SDK found${NC}"

# Step 2: Check ADB and device
echo ""
echo -e "${BLUE}Step 2: Checking USB connection...${NC}"
echo ""

if ! command -v adb &> /dev/null; then
    export PATH="$HOME/Library/Android/sdk/platform-tools:$PATH"
fi

if ! adb devices | grep -q "device$"; then
    echo -e "${RED}❌ No Android device found!${NC}"
    echo ""
    echo "Please:"
    echo "  1. Connect your phone via USB"
    echo "  2. Enable USB Debugging:"
    echo "     Settings → About Phone → Build Number (tap 7x)"
    echo "     Settings → Developer options → USB Debugging ON"
    echo "  3. Run this script again"
    echo ""
    exit 1
fi

DEVICE=$(adb devices | grep "device$" | head -1 | awk '{print $1}')
echo -e "${GREEN}✓ Device found: ${DEVICE}${NC}"

# Step 3: Create local.properties
echo ""
echo -e "${BLUE}Step 3: Configuring build...${NC}"
echo ""

echo "sdk.dir=$HOME/Library/Android/sdk" > local.properties
echo -e "${GREEN}✓ Build configuration ready${NC}"

# Step 4: Build
echo ""
echo -e "${BLUE}Step 4: Building Android app...${NC}"
echo "This may take 2-5 minutes on first run"
echo ""

if ./gradlew clean assembleDebug > /dev/null 2>&1; then
    echo -e "${GREEN}✓ Build successful!${NC}"
else
    echo -e "${RED}❌ Build failed!${NC}"
    echo "Run: ./gradlew clean assembleDebug"
    exit 1
fi

# Step 5: Install
echo ""
echo -e "${BLUE}Step 5: Installing app on device...${NC}"
echo ""

if adb install -r app/build/outputs/apk/debug/app-debug.apk > /dev/null 2>&1; then
    echo -e "${GREEN}✓ App installed successfully!${NC}"
else
    echo -e "${RED}❌ Installation failed!${NC}"
    exit 1
fi

# Step 6: Launch
echo ""
echo -e "${BLUE}Step 6: Launching app...${NC}"
echo ""

adb shell am start -n com.d2dtracker/com.d2dtracker.MainActivity

echo ""
echo -e "${GREEN}✅ DEPLOYMENT COMPLETE!${NC}"
echo ""
echo "Your Personal Life Tracker is now running on your Android phone!"
echo ""
echo "Quick tips:"
echo "  - Grant any permission prompts when asked"
echo "  - Start by clicking the '+' button to add your first entry"
echo "  - Check the Home tab for a daily overview"
echo ""
echo "Need help? See: DEPLOYMENT_GUIDE.md"
echo ""
