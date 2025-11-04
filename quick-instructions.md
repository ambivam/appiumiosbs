# Quick BrowserStack iOS Testing Guide

## 🚀 5-Minute Setup

### Step 1: Get BrowserStack Credentials
1. Sign up at [browserstack.com](https://browserstack.com)
2. Go to **Account Settings** → **Access Key**
3. Copy your **Username** and **Access Key**

### Step 2: Upload App to BrowserStack
```bash
curl -u "YOUR_USERNAME:YOUR_ACCESS_KEY" \
-X POST "https://api-cloud.browserstack.com/app-automate/upload" \
-F "file=@BStackSampleApp.ipa"
```
**Copy the `app_url` from response** (starts with `bs://`)

### Step 3: Configure Credentials
Edit `src/test/resources/browserstack.properties`:
```properties
browserstack.username=YOUR_BROWSERSTACK_USERNAME
browserstack.accesskey=YOUR_BROWSERSTACK_ACCESS_KEY
browserstack.ios.app.url=bs://your_app_url_here
```

### Step 4: Install Dependencies
```bash
mvn clean install
```

### Step 5: Run Tests
```bash
# Windows
run-browserstack-tests.bat

# Or with Maven
mvn clean test -P browserstack-test
```

## ✅ Expected Result
```
✓ BrowserStack session started
✓ Text input test passed  
✓ Text output verification passed
📊 View results: https://app-automate.browserstack.com/dashboard
```

## 🔧 Quick Troubleshooting
- **Authentication failed**: Check username/access key in properties file
- **App not found**: Re-upload app and update `bs://` URL
- **Build failed**: Run `mvn clean install` first

## 📱 Test on Different Devices
Update in `browserstack.properties`:
```properties
browserstack.ios.device=iPhone 15 Pro
browserstack.ios.os.version=17
```

**Available devices**: iPhone 15 Pro, iPhone 14, iPhone 13, iPad Pro, iPad Air

---
**That's it! Your iOS tests are now running on real devices in the BrowserStack cloud.**
