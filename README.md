# iOS TestNG Appium Automation Framework

## Overview

This iOS mobile automation framework is based on the BrowserStack TestNG Appium examples, providing a solid foundation for iOS app testing using TestNG, Appium, and Java.

## 📁 Project Structure

```
ios_mobileautomation/
├── src/
│   └── test/
│       ├── java/
│       │   └── com/
│       │       └── browserstack/
│       │           ├── AppiumTest.java          # Base test class
│       │           ├── FirstTest.java           # Basic iOS interaction test
│       │           └── LocalTest.java           # BrowserStack Local test
│       └── resources/
│           └── com/
│               └── browserstack/
│                   ├── sample-test.testng.xml       # TestNG suite for basic tests
│                   └── sample-local-test.testng.xml # TestNG suite for local tests
├── pom.xml                                      # Maven configuration
├── build.gradle                                 # Gradle configuration
├── settings.gradle                              # Gradle settings
├── browserstack.yml                             # BrowserStack configuration
└── README.md                                    # This file
```

## 🚀 Quick Start

### Prerequisites

1. **Java 11+** - Ensure Java 11 or higher is installed
2. **Maven or Gradle** - Build tool for dependency management
3. **Appium Server** - For local testing
4. **Xcode** - For iOS Simulator (macOS only)
5. **BrowserStack Account** - For cloud testing (optional)

### Setup Steps

1. **Clone/Download the project**
   ```bash
   # Navigate to the project directory
   cd ios_mobileautomation
   ```

2. **Install Dependencies**
   
   **Using Maven:**
   ```bash
   mvn clean install
   ```
   
   **Using Gradle:**
   ```bash
   ./gradlew build
   ```

3. **Start Appium Server** (for local testing)
   ```bash
   appium --port 4723
   ```

4. **Run Tests**
   
   **Using Maven:**
   ```bash
   # Run basic test
   mvn test -P sample-test
   
   # Run local test
   mvn test -P sample-local-test
   ```
   
   **Using Gradle:**
   ```bash
   # Run basic test
   ./gradlew sampleTest
   
   # Run local test
   ./gradlew sampleLocalTest
   ```

## 📱 Test Classes

### AppiumTest.java (Base Class)
- **Purpose**: Base test class for all iOS tests
- **Features**: 
  - iOS driver setup and teardown
  - Uses XCUITestOptions for iOS testing
  - Connects to local Appium server (127.0.0.1:4723)
- **Usage**: Extend this class for all iOS test classes

### FirstTest.java
- **Purpose**: Basic iOS app interaction test
- **Features**:
  - Text button interaction
  - Text input/output validation
  - Uses accessibility IDs for element location
- **Test Flow**:
  1. Click "Text Button"
  2. Enter text in "Text Input"
  3. Verify text appears in "Text Output"

### LocalTest.java
- **Purpose**: BrowserStack Local connectivity test
- **Features**:
  - Tests BrowserStack Local tunnel functionality
  - Screenshot capture on failure
  - Custom wait conditions
- **Test Flow**:
  1. Click "TestBrowserStackLocal" button
  2. Wait for connectivity result
  3. Verify "Up and running" message

## 🔧 Configuration

### BrowserStack Configuration (browserstack.yml)
```yaml
userName: ${BROWSERSTACK_USERNAME}
accessKey: ${BROWSERSTACK_ACCESS_KEY}
framework: testng
buildName: iOS TestNG Appium Build
projectName: iOS Mobile Automation
platforms:
  - os: ios
    osVersion: "16"
    deviceName: iPhone 14
    app: bs://sample.app
```

### Environment Variables
Set the following environment variables for BrowserStack testing:
```bash
export BROWSERSTACK_USERNAME="your_username"
export BROWSERSTACK_ACCESS_KEY="your_access_key"
```

## 🎯 Element Location Strategies

### 1. Accessibility ID (Recommended for iOS)
```java
driver.findElement(AppiumBy.accessibilityId("Text Button"));
```

### 2. XPath
```java
driver.findElement(AppiumBy.xpath("//XCUIElementTypeButton[@name='Text Button']"));
```

### 3. Class Chain (iOS-specific)
```java
driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`name == 'Text Button'`]"));
```

## 🚀 Execution Options

### Local Execution
```bash
# Ensure Appium server is running
appium --port 4723

# Run tests
mvn test -P sample-test
```

### BrowserStack Execution
```bash
# Set environment variables
export BROWSERSTACK_USERNAME="your_username"
export BROWSERSTACK_ACCESS_KEY="your_access_key"

# Upload your app to BrowserStack and update browserstack.yml
# Run tests
mvn test -P sample-test
```

## 📊 Test Reports

- **TestNG Reports**: Generated in `target/surefire-reports/`
- **Console Output**: Detailed test execution logs
- **Screenshots**: Captured on test failures (LocalTest)

## 🔍 Sample App Requirements

The tests are designed to work with a sample iOS app that has the following elements:

- **Text Button**: Button with accessibility ID "Text Button"
- **Text Input**: Text field with accessibility ID "Text Input"  
- **Text Output**: Label with accessibility ID "Text Output"
- **TestBrowserStackLocal**: Button for BrowserStack Local testing
- **ResultBrowserStackLocal**: Label showing Local test results

## 🐛 Troubleshooting

### Common Issues

1. **Element Not Found**
   - Verify accessibility IDs in your app
   - Use Appium Inspector to identify elements
   - Check if app is in the correct state

2. **Driver Creation Failed**
   - Ensure Appium server is running on port 4723
   - Verify iOS Simulator is available
   - Check Appium and iOS versions compatibility

3. **BrowserStack Issues**
   - Verify credentials are set correctly
   - Check app upload status
   - Ensure browserstack.yml configuration is correct

### Debug Tips
```bash
# Check Appium server status
curl http://localhost:4723/wd/hub/status

# Run Appium with debug logs
appium --port 4723 --log-level debug

# Check iOS simulators (macOS only)
xcrun simctl list devices
```

## 📚 Dependencies

### Core Dependencies
- **TestNG 7.8.0**: Testing framework
- **Selenium 4.15.0**: WebDriver implementation
- **Appium Java Client 8.6.0**: Appium bindings for Java
- **Commons IO 2.11.0**: File operations
- **BrowserStack Java SDK**: BrowserStack integration

### Build Tools
- **Maven 3.6+**: Dependency management and build
- **Gradle 7.0+**: Alternative build tool

## 🔗 Useful Links

- **Appium Documentation**: http://appium.io/docs/en/
- **TestNG Documentation**: https://testng.org/doc/
- **BrowserStack Appium**: https://www.browserstack.com/appium
- **iOS Testing Guide**: https://developer.apple.com/testing/

## 📝 Best Practices

1. **Use Accessibility IDs**: Most reliable for iOS element identification
2. **Implement Explicit Waits**: Handle dynamic content loading
3. **Take Screenshots**: Essential for debugging failures
4. **Organize Tests**: Use TestNG groups and priorities
5. **Handle App States**: Consider background/foreground scenarios
6. **Use Page Object Model**: For better test maintainability

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Submit a pull request

## 📄 License

This project is based on BrowserStack's open-source examples and follows the same licensing terms.

---

**Note**: This framework is designed as a starting point for iOS mobile automation. Customize it according to your specific app requirements and testing needs.
