# Quick Start Guide

## 🚀 Get Started in 5 Minutes

### 1. Prerequisites Check
- ✅ Java 11+ installed (JDK 25 tested and working)
- ✅ Maven 3.6+ installed
- ✅ Appium Server installed (`npm install -g appium`)
- ✅ BrowserStack account (for cloud testing)

### 2. Setup Project
```bash
# Navigate to project directory
cd ios_mobileautomation

# Install dependencies (skip tests during setup)
mvn clean compile test-compile
```

### 3. Configure BrowserStack (Cloud Testing)
1. **Update credentials** in `src/test/resources/browserstack.properties`:
   ```properties
   browserstack.username=YOUR_BROWSERSTACK_USERNAME
   browserstack.accesskey=YOUR_BROWSERSTACK_ACCESS_KEY
   ```

2. **Upload your app** to BrowserStack:
   ```bash
   # Use the provided PowerShell script
   powershell -ExecutionPolicy Bypass -File upload-app.ps1
   ```

3. **Update app URL** in `browserstack.properties` with the returned `bs://` URL

### 4. Run BrowserStack Tests (Recommended)
```bash
# Run BrowserStack cloud tests
mvn test -P browserstack-test

# Or use the batch script
run-browserstack-tests.bat
```

### 5. Run Local Tests (Optional)
```bash
# Start Appium server first
appium --port 4723

# Then run local tests
mvn test -P sample-local-test

# Or use batch script
run-tests.bat --test sample-local-test
```

## 📱 What the Tests Do

### BrowserStackFirstTest (Cloud Testing)
- ✅ **Connects to BrowserStack cloud**
- ✅ **Launches app on real iPhone 14**
- ✅ **Clicks "Text Button"**
- ✅ **Enters text: hello@browserstack.com**
- ✅ **Verifies text output matches input**
- ✅ **Records video and captures logs**

### FirstTest (Local Testing)
- Runs on local iOS Simulator
- Same test flow as BrowserStack version
- Requires Appium server running locally

### LocalTest (BrowserStack Local)
- Tests BrowserStack Local connectivity
- Takes screenshots on failure
- Verifies local app functionality

## ✅ **Success Example**
```
=== Starting BrowserStack iOS Test Setup ===
✓ BrowserStack configuration loaded successfully
✓ BrowserStack iOS Driver initialized successfully
✓ BrowserStack Session: 243a857a9acc9830fffc51810d9f611ca4c59ad3
✓ Text input test passed
✓ Text output verification successful
📊 View results: https://app-automate.browserstack.com/dashboard
```

## 🔧 Configuration Files

### Key Configuration Files:
- `src/test/resources/browserstack.properties` - BrowserStack credentials and settings
- `src/test/resources/com/browserstack/browserstack-test.testng.xml` - Test suite configuration
- `pom.xml` - Maven dependencies (Appium 9.3.0, Selenium 4.25.0)

### Tested Versions:
- **Java**: JDK 25 (compatible with JDK 11+)
- **Appium**: 9.3.0
- **Selenium**: 4.25.0
- **TestNG**: 7.8.0
- **Device**: iPhone 14, iOS 16

## 🎯 Sample App Requirements

Your iOS app should have these elements:
- Button with accessibility ID: `"Text Button"`
- Text field with accessibility ID: `"Text Input"`
- Label with accessibility ID: `"Text Output"`
- Button with accessibility ID: `"TestBrowserStackLocal"` (for Local tests)
- Label with accessibility ID: `"ResultBrowserStackLocal"` (for Local tests)

## 🐛 Troubleshooting

### Common Issues & Solutions:

#### 1. **Authorization required** (BrowserStack)
```bash
# Solution: Re-upload app to get fresh URL
powershell -ExecutionPolicy Bypass -File upload-app.ps1
# Update the bs:// URL in browserstack.properties
```

#### 2. **Compilation errors**
```bash
# Solution: Clean and recompile
mvn clean compile test-compile
```

#### 3. **HTTP Client factory errors**
- ✅ **Fixed**: Updated to Appium 9.3.0 + Selenium 4.25.0
- ✅ **Fixed**: Added proper JVM arguments in pom.xml

#### 4. **Local Appium issues**
```bash
# Check Appium status
curl http://localhost:4723/wd/hub/status

# Kill existing processes (Windows)
taskkill /f /im node.exe

# Restart Appium
appium --port 4723
```

### Quick Diagnostic Commands:
```bash
# Check Java version
java -version

# Check Maven version
mvn -version

# Test BrowserStack credentials
powershell -ExecutionPolicy Bypass -File check-account.ps1

# Compile only (no tests)
mvn clean compile test-compile
```

## 📊 Understanding Results

### ✅ **Success Indicators:**
- `✓ BrowserStack iOS Driver initialized successfully`
- `✓ Text input test passed`
- `✓ Text output verification successful`
- Session ID displayed
- Dashboard URL provided

### ❌ **Failure Indicators:**
- `Authorization required` - Check credentials/app URL
- `SessionNotCreatedException` - BrowserStack connection issue
- `NoSuchMethodError` - Version compatibility issue
- Element not found - Check accessibility IDs

## 🔄 Next Steps

1. **View test results**: Visit BrowserStack dashboard for videos and logs
2. **Add more tests**: Extend `BrowserStackFirstTest` class
3. **Test different devices**: Update `browserstack.ios.device` in properties
4. **Integrate CI/CD**: Use `mvn test -P browserstack-test` in pipelines
5. **Add parallel testing**: Configure TestNG for multiple devices

## 📚 Learn More

- **Detailed Instructions**: [INSTRUCTIONS.md](INSTRUCTIONS.md)
- **Quick Setup**: [quick-instructions.md](quick-instructions.md)
- **BrowserStack Docs**: https://www.browserstack.com/docs/app-automate
- **Appium Docs**: http://appium.io/docs/en/

---

## 🎉 **Ready to Test!**

**BrowserStack Cloud Testing (Recommended):**
```bash
mvn test -P browserstack-test
```

**Local Testing:**
```bash
appium --port 4723
mvn test -P sample-local-test
```

**View Results:** https://app-automate.browserstack.com/dashboard
