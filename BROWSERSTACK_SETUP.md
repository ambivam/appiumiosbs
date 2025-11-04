# BrowserStack iOS Testing Setup Guide

## 🚀 Quick Setup for BrowserStack

### Step 1: Get Your BrowserStack App URL

1. **Upload your IPA to BrowserStack:**
   ```bash
   curl -u "YOUR_USERNAME:YOUR_ACCESS_KEY" \
   -X POST "https://api-cloud.browserstack.com/app-automate/upload" \
   -F "file=@BStackSampleApp.ipa"
   ```

2. **Note the response - you'll get something like:**
   ```json
   {
     "app_url": "bs://abc123def456...",
     "custom_id": "SampleApp",
     "shareable_id": "your_username/SampleApp"
   }
   ```

3. **Copy the `app_url` (starts with `bs://`)**

### Step 2: Configure BrowserStack Properties

Open `src/test/resources/browserstack.properties` and update:

```properties
# Your BrowserStack credentials
browserstack.username=YOUR_BROWSERSTACK_USERNAME
browserstack.accesskey=YOUR_BROWSERSTACK_ACCESS_KEY

# Your uploaded app URL (from Step 1)
browserstack.ios.app.url=bs://abc123def456...

# Device configuration (optional - defaults are provided)
browserstack.ios.device=iPhone 14
browserstack.ios.os.version=16
```

### Step 3: Run BrowserStack Tests

```bash
# Windows
run-browserstack-tests.bat

# Or manually with Maven
mvn clean test -P browserstack-test
```

## 📋 Complete Configuration Options

### Required Settings
```properties
browserstack.username=your_username_here
browserstack.accesskey=your_access_key_here
browserstack.ios.app.url=bs://your_app_id_here
```

### Optional Device Settings
```properties
# iOS Device Options
browserstack.ios.device=iPhone 14 Pro Max
browserstack.ios.os.version=16
browserstack.ios.real.mobile=true

# Available iOS Devices:
# - iPhone 14 Pro Max, iPhone 14 Pro, iPhone 14, iPhone 14 Plus
# - iPhone 13 Pro Max, iPhone 13 Pro, iPhone 13, iPhone 13 mini
# - iPhone 12 Pro Max, iPhone 12 Pro, iPhone 12, iPhone 12 mini
# - iPhone SE 2022, iPhone 11 Pro Max, iPhone 11 Pro, iPhone 11
# - iPhone XS Max, iPhone XS, iPhone XR, iPhone X
# - iPad Pro 12.9 2022, iPad Air 5, iPad 9th, iPad mini 6
```

### Test Configuration
```properties
# Project Information
browserstack.project=My iOS App Tests
browserstack.build=Build ${timestamp}

# Debug Options
browserstack.debug=true
browserstack.video=true
browserstack.network.logs=true
browserstack.console.logs=errors

# BrowserStack Local (for testing local/staging apps)
browserstack.local=false
browserstack.local.identifier=
```

## 🔧 Advanced Configuration

### Environment Variables (Alternative to properties file)
```bash
export BROWSERSTACK_USERNAME="your_username"
export BROWSERSTACK_ACCESS_KEY="your_access_key"
export BROWSERSTACK_APP_URL="bs://your_app_id"
```

### Multiple Device Testing
Create separate properties files for different devices:
- `browserstack-iphone14.properties`
- `browserstack-ipad.properties`
- `browserstack-iphone13.properties`

## 📱 Supported Test Scenarios

### Basic Tests Available:
1. **BrowserStackFirstTest**
   - Text input/output validation
   - Basic app navigation
   - Element interaction verification

2. **Custom Tests**
   - Extend `BrowserStackAppiumTest` class
   - Use `ConfigManager.getInstance()` for configuration
   - Access BrowserStack-specific capabilities

## 🔍 Debugging and Monitoring

### BrowserStack Dashboard
- **URL**: https://app-automate.browserstack.com/dashboard
- **Features**: 
  - Live test execution view
  - Video recordings
  - Network logs
  - Console logs
  - Screenshots
  - Performance metrics

### Local Debugging
```java
// In your test class
System.out.println("🔗 BrowserStack Session: " + driver.getSessionId());
System.out.println("📊 Dashboard: https://app-automate.browserstack.com/dashboard");
```

## 🚨 Troubleshooting

### Common Issues:

1. **Authentication Failed**
   ```
   Solution: Verify username and access key in browserstack.properties
   ```

2. **App Not Found (bs:// URL invalid)**
   ```
   Solution: Re-upload app and update the bs:// URL in properties
   ```

3. **Device Not Available**
   ```
   Solution: Check available devices in BrowserStack dashboard
   Update browserstack.ios.device in properties
   ```

4. **Test Timeout**
   ```
   Solution: Increase timeout values in browserstack.properties:
   browserstack.idle.timeout=600
   browserstack.new.command.timeout=600
   ```

### Debug Commands:
```bash
# Verify app upload
curl -u "USERNAME:ACCESS_KEY" \
"https://api-cloud.browserstack.com/app-automate/recent_apps"

# Check available devices
curl -u "USERNAME:ACCESS_KEY" \
"https://api-cloud.browserstack.com/app-automate/devices.json"
```

## 📊 Test Results

### What You'll See:
- ✅ **Success**: Green tests in BrowserStack dashboard
- 📹 **Video**: Complete test execution recording
- 📋 **Logs**: Detailed step-by-step execution logs
- 📸 **Screenshots**: Automatic screenshots at key points
- 🌐 **Network**: All network requests/responses
- ⚡ **Performance**: App performance metrics

### Sample Output:
```
=== Starting BrowserStack iOS Test Setup ===
✓ BrowserStack configuration loaded successfully
📱 App: bs://abc123def456...
📱 Device: iPhone 14
📱 OS Version: 16
✅ BrowserStack iOS Driver initialized successfully
🔗 BrowserStack Session: 1234567890abcdef
```

## 🔄 Next Steps

1. **Run your first test**: Use `run-browserstack-tests.bat`
2. **Check results**: Visit BrowserStack dashboard
3. **Add more tests**: Create new test classes extending `BrowserStackAppiumTest`
4. **Integrate CI/CD**: Use Maven commands in your pipeline
5. **Scale testing**: Add parallel execution and multiple devices

---

**Ready to test on BrowserStack? Update your configuration and run `run-browserstack-tests.bat`!**
