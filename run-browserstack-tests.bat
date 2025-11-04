@echo off
echo ========================================
echo BrowserStack iOS TestNG Appium Runner
echo ========================================
echo.

echo Please ensure you have updated the following in browserstack.properties:
echo 1. browserstack.username=YOUR_BROWSERSTACK_USERNAME
echo 2. browserstack.accesskey=YOUR_BROWSERSTACK_ACCESS_KEY
echo 3. browserstack.ios.app.url=bs://your-uploaded-app-id-here
echo.

REM Check if browserstack.properties exists
if not exist "src\test\resources\browserstack.properties" (
    echo ❌ ERROR: browserstack.properties file not found!
    echo Please ensure the file exists in src\test\resources\
    pause
    exit /b 1
)

echo ✓ Found browserstack.properties file
echo.

echo Configuration Steps:
echo 1. Update browserstack.properties with your credentials
echo 2. Upload your IPA to BrowserStack and get the bs:// URL
echo 3. Update browserstack.ios.app.url in the properties file
echo.

set /p continue="Have you updated the configuration? (y/n): "
if /i not "%continue%"=="y" (
    echo.
    echo Please update the configuration first:
    echo - Open: src\test\resources\browserstack.properties
    echo - Update your BrowserStack username and access key
    echo - Update the app URL with your uploaded IPA's bs:// URL
    echo.
    pause
    exit /b 0
)

echo.
echo Starting BrowserStack iOS tests...
echo ========================================

REM Run BrowserStack tests
mvn clean test -P browserstack-test

echo.
echo ========================================
echo BrowserStack test execution completed!
echo.
echo Check the results at:
echo 🔗 BrowserStack Dashboard: https://app-automate.browserstack.com/dashboard
echo 📊 Local Reports: target\surefire-reports\
echo.

pause
