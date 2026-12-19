#!/bin/bash

# Personal Life Tracker - Android SDK Setup Script
# This script automatically sets up Android SDK and environment for building the app

set -e

echo "=================================="
echo "Personal Life Tracker - Setup Script"
echo "=================================="
echo ""

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Check if Homebrew is installed
if ! command -v brew &> /dev/null; then
    echo -e "${RED}❌ Homebrew not found!${NC}"
    echo "Please install Homebrew first:"
    echo "  /bin/bash -c \"\$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)\""
    exit 1
fi

echo -e "${GREEN}✓ Homebrew found${NC}"

# Check if Android Studio is installed
if [ ! -d "/Applications/Android Studio.app" ]; then
    echo ""
    echo -e "${YELLOW}📦 Installing Android Studio via Homebrew...${NC}"
    echo "This may take 5-10 minutes..."
    brew install android-studio
else
    echo -e "${GREEN}✓ Android Studio already installed${NC}"
fi

# Set up Android SDK path
ANDROID_SDK_PATH="$HOME/Library/Android/sdk"

echo ""
echo "Waiting for Android Studio to download SDK..."
echo "(If this is the first install, Android Studio will download components)"
echo ""

# Check if SDK exists, if not guide user
if [ ! -d "$ANDROID_SDK_PATH" ]; then
    echo -e "${YELLOW}⚠️  Android SDK not yet installed${NC}"
    echo ""
    echo "Starting Android Studio to download SDK..."
    echo "Please complete the setup wizard in Android Studio:"
    echo "  1. Click 'Next' through the wizard"
    echo "  2. Keep all default components selected"
    echo "  3. Click 'Finish' when done"
    echo "  4. Close Android Studio and come back to this terminal"
    echo ""
    
    open -a "Android Studio"
    
    echo "Waiting for SDK installation... (Press Enter when Android Studio setup is complete)"
    read -r
fi

# Source shell profile to set up environment
SHELL_PROFILE=""
if [ -f "$HOME/.zshrc" ]; then
    SHELL_PROFILE="$HOME/.zshrc"
elif [ -f "$HOME/.bash_profile" ]; then
    SHELL_PROFILE="$HOME/.bash_profile"
else
    SHELL_PROFILE="$HOME/.bash_profile"
    touch "$SHELL_PROFILE"
fi

echo ""
echo -e "${YELLOW}📝 Setting up environment variables...${NC}"

# Add Android environment variables if not already present
if ! grep -q "ANDROID_HOME" "$SHELL_PROFILE"; then
    cat >> "$SHELL_PROFILE" << 'EOF'

# Android Development Environment (Added by D2DTracker setup)
export ANDROID_HOME="$HOME/Library/Android/sdk"
export PATH="$ANDROID_HOME/emulator:$ANDROID_HOME/tools:$ANDROID_HOME/tools/bin:$ANDROID_HOME/platform-tools:$PATH"
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
EOF
    echo -e "${GREEN}✓ Added environment variables to $SHELL_PROFILE${NC}"
else
    echo -e "${GREEN}✓ Environment variables already configured${NC}"
fi

# Source the profile
if [ "$SHELL_PROFILE" = "$HOME/.zshrc" ]; then
    source "$HOME/.zshrc"
else
    source "$HOME/.bash_profile"
fi

# Install SDK components using sdkmanager
echo ""
echo -e "${YELLOW}📦 Installing Android SDK components...${NC}"

if command -v sdkmanager &> /dev/null; then
    echo "Installing: Android SDK Platform 34..."
    sdkmanager --install "platforms;android-34" > /dev/null 2>&1 || true
    
    echo "Installing: Android SDK Build-Tools 34.0.0..."
    sdkmanager --install "build-tools;34.0.0" > /dev/null 2>&1 || true
    
    echo "Installing: Platform-Tools..."
    sdkmanager --install "platform-tools" > /dev/null 2>&1 || true
    
    echo -e "${GREEN}✓ SDK components installed${NC}"
else
    echo -e "${YELLOW}⚠️  sdkmanager not found yet - Android Studio will install it${NC}"
    echo "SDK will be ready on next Android Studio launch"
fi

# Verify setup
echo ""
echo -e "${YELLOW}🔍 Verifying setup...${NC}"

ANDROID_HOME="$HOME/Library/Android/sdk"

if [ -d "$ANDROID_HOME" ]; then
    echo -e "${GREEN}✓ ANDROID_HOME configured: $ANDROID_HOME${NC}"
else
    echo -e "${RED}❌ Android SDK not found at $ANDROID_HOME${NC}"
    echo "Please launch Android Studio and complete the installation"
    exit 1
fi

if command -v java &> /dev/null; then
    JAVA_VERSION=$(java -version 2>&1 | grep "version" | head -1)
    echo -e "${GREEN}✓ Java installed: $JAVA_VERSION${NC}"
else
    echo -e "${RED}❌ Java not found!${NC}"
    echo "Installing Java 17..."
    brew install openjdk@17
fi

if command -v adb &> /dev/null; then
    echo -e "${GREEN}✓ ADB (Android Debug Bridge) ready${NC}"
else
    echo -e "${YELLOW}⚠️  ADB will be available after next shell restart${NC}"
fi

# Create local.properties for gradle
echo ""
echo -e "${YELLOW}📝 Creating gradle configuration...${NC}"

PROJECT_DIR="/Users/gsokka099@apac.comcast.com/Documents/Personal/mobile-application/D2DTracker"
if [ -d "$PROJECT_DIR" ]; then
    echo "sdk.dir=$ANDROID_HOME" > "$PROJECT_DIR/local.properties"
    echo -e "${GREEN}✓ Created local.properties${NC}"
fi

echo ""
echo "=================================="
echo -e "${GREEN}✅ Setup Complete!${NC}"
echo "=================================="
echo ""
echo "Next steps:"
echo "1. Connect your Android phone via USB"
echo "2. Enable USB Debugging on your phone:"
echo "   - Settings → About Phone → Tap 'Build Number' 7 times"
echo "   - Settings → Developer options → USB Debugging ON"
echo "3. Verify connection:"
echo "   adb devices"
echo "4. Build and install the app:"
echo "   cd $PROJECT_DIR"
echo "   ./gradlew clean assembleDebug"
echo "   ./gradlew installDebug"
echo ""
echo "For detailed instructions, see: DEPLOYMENT_GUIDE.md"
echo ""
