# iOS Mobile Automation Test Execution Instructions

## 📋 Table of Contents
1. [Prerequisites](#prerequisites)
2. [Environment Setup](#environment-setup)
3. [Project Setup](#project-setup)
4. [Test Execution Methods](#test-execution-methods)
5. [Local Testing](#local-testing)
6. [BrowserStack Cloud Testing](#browserstack-cloud-testing)
7. [Test Results and Reports](#test-results-and-reports)
8. [Troubleshooting](#troubleshooting)
9. [Advanced Configuration](#advanced-configuration)

---

## 🔧 Prerequisites

### Required Software
- **Java 11 or higher** - Verify with `java -version`
- **Maven 3.6+** - Verify with `mvn -version`
- **Node.js 14+** - For Appium installation
- **Appium Server** - Install globally with `npm install -g appium`
- **iOS Simulator** (for local testing) - Xcode required on macOS
- **BrowserStack Account** (for cloud testing) - Sign up at browserstack.com

### System Requirements
- **Windows**: Windows 10/11 with PowerShell
- **macOS**: macOS 10.15+ with Xcode installed
- **Memory**: Minimum 8GB RAM recommended
- **Storage**: At least 2GB free space

---

## 🌍 Environment Setup

### Step 1: Install Java 11+
```bash
# Windows (using Chocolatey)
choco install openjdk11

# macOS (using Homebrew)
brew install openjdk@11

# Verify installation
java -version
```

### Step 2: Install Maven
```bash
# Windows (using Chocolatey)
choco install maven

# macOS (using Homebrew)
brew install maven

# Verify installation
mvn -version
```

### Step 3: Install Node.js and Appium
```bash
# Install Node.js (if not already installed)
# Download from: https://nodejs.org/

# Install Appium globally
npm install -g appium

# Verify Appium installation
appium -v
```

### Step 4: Set Environment Variables (Optional)
```bash
# Windows PowerShell
$env:JAVA_HOME = "C:\Program Files\Java\jdk-11.0.x"
$env:MAVEN_HOME = "C:\Program Files\Apache\maven"

# macOS/Linux
export JAVA_HOME=/usr/lib/jvm/java-11-openjdk
export MAVEN_HOME=/usr/share/maven
```

---

## 📁 Project Setup

### Step 1: Clone/Download Project
```bash
# If using Git
git clone <repository-url>
cd ios_mobileautomation

# Or download and extract ZIP file
cd ios_mobileautomation
```

### Step 2: Install Dependencies
```bash
# Navigate to project directory
cd ios_mobileautomation

# Install Maven dependencies
mvn clean install

# Alternative: Using Gradle (if preferred)
./gradlew build
```

### Step 3: Verify Project Structure
```
ios_mobileautomation/
├── src/
│   └── test/
│       ├── java/
│       │   └── com/browserstack/
│       │       ├── AppiumTest.java
│       │       ├── FirstTest.java
│       │       └── LocalTest.java
│       └── resources/
│           ├── browserstack.properties
│           └── com/browserstack/
│               ├── sample-test.testng.xml
│               ├── sample-local-test.testng.xml
│               └── browserstack-test.testng.xml
├── pom.xml
├── build.gradle
├── run-tests.bat
├── run-tests.sh
└── BStackSampleApp.ipa
```

---

## 🚀 Test Execution Methods

### Method 1: Using Batch Scripts (Recommended)
```bash
# Windows
run-tests.bat

# macOS/Linux
chmod +x run-tests.sh
./run-tests.sh
```

### Method 2: Direct Maven Commands
```bash
# Basic test execution
mvn clean test -P sample-test

# Local test execution
mvn clean test -P sample-local-test

# BrowserStack cloud testing
mvn clean test -P browserstack-test
```

### Method 3: Using Gradle
```bash
# Basic test
./gradlew sampleTest

# Local test
./gradlew sampleLocalTest

# All tests
./gradlew test
```

---

## 🏠 Local Testing

### Step 1: Start Appium Server
```bash
# Start Appium server on default port 4723
appium --port 4723

# Alternative: Start with specific configuration
appium --port 4723 --log-level info --log-timestamp
```

### Step 2: Verify Appium Server
```bash
# Check if Appium is running
curl http://localhost:4723/wd/hub/status

# Expected response: {"value":{"ready":true,"message":"The server is ready to accept new sessions"}}
```

### Step 3: Prepare iOS Simulator (macOS only)
```bash
# List available simulators
xcrun simctl list devices

# Boot a specific simulator
xcrun simctl boot "iPhone 14"

# Open Simulator app
open -a Simulator
```

### Step 4: Run Local Tests
```bash
# Using batch script
run-tests.bat --test sample-local-test

# Using Maven directly
mvn clean test -P sample-local-test

# Using Gradle
./gradlew sampleLocalTest
```

### Expected Local Test Output:
```
========================================
iOS TestNG Appium Test Runner
========================================

Configuration:
- Test Type: sample-local-test
- Build Tool: maven

✓ Appium server is running

Starting iOS tests...
========================================

[TestNG] Running: src/test/resources/com/browserstack/sample-local-test.testng.xml

LocalTest.canSendText:
✓ Text input test passed
✓ Text output verification passed

===============================================
sample-local-test
Total tests run: 1, Passes: 1, Failures: 0, Skips: 0
===============================================

Test execution completed!
```

---

## ☁️ BrowserStack Cloud Testing

### Step 1: Configure BrowserStack Credentials

#### Option A: Update Properties File
Edit `src/test/resources/browserstack.properties`:
```properties
# Your BrowserStack credentials
browserstack.username=YOUR_BROWSERSTACK_USERNAME
browserstack.accesskey=YOUR_BROWSERSTACK_ACCESS_KEY

# App configuration
browserstack.ios.app.url=bs://your_app_id_here
browserstack.ios.device=iPhone 14
browserstack.ios.os.version=16
```

#### Option B: Use Environment Variables
```bash
# Windows PowerShell
$env:BROWSERSTACK_USERNAME = "your_username"
$env:BROWSERSTACK_ACCESS_KEY = "your_access_key"
$env:BROWSERSTACK_APP_URL = "bs://your_app_id"

# macOS/Linux
export BROWSERSTACK_USERNAME="your_username"
export BROWSERSTACK_ACCESS_KEY="your_access_key"
export BROWSERSTACK_APP_URL="bs://your_app_id"
```

### Step 2: Upload App to BrowserStack
```bash
# Upload the sample app
curl -u "YOUR_USERNAME:YOUR_ACCESS_KEY" \
-X POST "https://api-cloud.browserstack.com/app-automate/upload" \
-F "file=@BStackSampleApp.ipa"

# Response will contain app_url like: bs://abc123def456...
# Copy this URL to browserstack.properties
```

### Step 3: Run BrowserStack Tests
```bash
# Using batch script
run-browserstack-tests.bat

# Using Maven directly
mvn clean test -P browserstack-test

# Using Gradle
./gradlew test -Dtest.profile=browserstack
```

### Expected BrowserStack Test Output:
```
=== Starting BrowserStack iOS Test Setup ===
✓ BrowserStack configuration loaded successfully
📱 App: bs://abc123def456...
📱 Device: iPhone 14
📱 OS Version: 16
✅ BrowserStack iOS Driver initialized successfully
🔗 BrowserStack Session: 1234567890abcdef

[TestNG] Running: src/test/resources/com/browserstack/browserstack-test.testng.xml

BrowserStackFirstTest.canSendText:
✓ BrowserStack session started
✓ Text input test passed
✓ Text output verification passed
✓ BrowserStack session ended

===============================================
browserstack-test
Total tests run: 1, Passes: 1, Failures: 0, Skips: 0
===============================================

📊 View results: https://app-automate.browserstack.com/dashboard
```

---

## 📊 Test Results and Reports

### TestNG Reports
```bash
# Location: target/surefire-reports/
├── index.html                    # Main report
├── testng-results.xml           # XML results
├── TEST-*.xml                   # Individual test results
└── emailable-report.html        # Email-friendly report
```

### BrowserStack Dashboard
- **URL**: https://app-automate.browserstack.com/dashboard
- **Features**:
  - Live test execution view
  - Video recordings of test runs
  - Network logs and console logs
  - Screenshots at each step
  - Performance metrics
  - Test history and trends

### Console Logs
```bash
# View detailed logs during execution
mvn clean test -P sample-test -X

# Save logs to file
mvn clean test -P sample-test > test-execution.log 2>&1
```

---

## 🔧 Troubleshooting

### Common Issues and Solutions

#### 1. Appium Server Not Running
**Error**: `Connection refused to localhost:4723`
**Solution**:
```bash
# Check if port is in use
netstat -an | findstr :4723

# Kill existing Appium processes
taskkill /f /im node.exe

# Restart Appium
appium --port 4723
```

#### 2. Java Version Issues
**Error**: `Unsupported class file major version`
**Solution**:
```bash
# Check Java version
java -version

# Ensure JAVA_HOME points to Java 11+
echo $JAVA_HOME

# Update Maven to use correct Java version
mvn -version
```

#### 3. Maven Dependencies Issues
**Error**: `Could not resolve dependencies`
**Solution**:
```bash
# Clean and reinstall dependencies
mvn clean install -U

# Clear local repository cache
rm -rf ~/.m2/repository/com/browserstack
mvn clean install
```

#### 4. BrowserStack Authentication Failed
**Error**: `Invalid username or access key`
**Solution**:
```bash
# Verify credentials
curl -u "USERNAME:ACCESS_KEY" \
"https://api-cloud.browserstack.com/app-automate/plan.json"

# Update browserstack.properties with correct credentials
```

#### 5. iOS Simulator Issues (macOS)
**Error**: `Unable to launch iOS Simulator`
**Solution**:
```bash
# Reset simulator
xcrun simctl shutdown all
xcrun simctl erase all

# Boot specific simulator
xcrun simctl boot "iPhone 14"
```

### Debug Mode Execution
```bash
# Enable verbose logging
mvn clean test -P sample-test -Dappium.log.level=debug

# Enable BrowserStack debug mode
# Add to browserstack.properties:
browserstack.debug=true
browserstack.video=true
browserstack.network.logs=true
```

---

## ⚙️ Advanced Configuration

### Parallel Test Execution
```xml
<!-- In testng.xml files -->
<suite name="ParallelSuite" parallel="tests" thread-count="3">
    <test name="Test1">
        <classes>
            <class name="com.browserstack.FirstTest"/>
        </classes>
    </test>
    <test name="Test2">
        <classes>
            <class name="com.browserstack.LocalTest"/>
        </classes>
    </test>
</suite>
```

### Custom Test Profiles
```bash
# Create custom Maven profile in pom.xml
mvn clean test -P custom-profile

# Run specific test class
mvn clean test -Dtest=FirstTest

# Run specific test method
mvn clean test -Dtest=FirstTest#canSendText
```

### Environment-Specific Configuration
```bash
# Development environment
mvn clean test -P sample-test -Denv=dev

# Staging environment
mvn clean test -P sample-test -Denv=staging

# Production environment
mvn clean test -P sample-test -Denv=prod
```

### CI/CD Integration
```yaml
# Example GitHub Actions workflow
name: iOS Tests
on: [push, pull_request]
jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v2
      - uses: actions/setup-java@v2
        with:
          java-version: '11'
      - name: Run tests
        run: mvn clean test -P browserstack-test
        env:
          BROWSERSTACK_USERNAME: ${{ secrets.BROWSERSTACK_USERNAME }}
          BROWSERSTACK_ACCESS_KEY: ${{ secrets.BROWSERSTACK_ACCESS_KEY }}
```

---

## 📞 Support and Resources

### Documentation Links
- **Appium**: http://appium.io/docs/
- **TestNG**: https://testng.org/doc/
- **BrowserStack**: https://www.browserstack.com/docs/app-automate
- **Maven**: https://maven.apache.org/guides/

### Getting Help
1. Check the troubleshooting section above
2. Review console logs and error messages
3. Verify all prerequisites are installed
4. Check BrowserStack dashboard for cloud test issues
5. Ensure Appium server is running for local tests

### Quick Commands Reference
```bash
# Setup
mvn clean install                    # Install dependencies
appium --port 4723                  # Start Appium server

# Local Testing
mvn clean test -P sample-local-test  # Run local tests
./run-tests.bat --test sample-local-test

# Cloud Testing
mvn clean test -P browserstack-test  # Run BrowserStack tests
./run-browserstack-tests.bat

# Debugging
mvn clean test -P sample-test -X     # Verbose output
mvn clean test -Dtest=FirstTest      # Run specific test
```

---

**🎉 You're now ready to execute iOS mobile automation tests! Start with local testing, then move to BrowserStack cloud testing for comprehensive device coverage.**
