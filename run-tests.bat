@echo off
echo ========================================
echo iOS TestNG Appium Test Runner
echo ========================================
echo.

REM Set default values
set TEST_TYPE=sample-test
set BUILD_TOOL=maven

REM Parse command line arguments
:parse
if "%~1"=="" goto :run
if "%~1"=="--test" (
    set TEST_TYPE=%~2
    shift
    shift
    goto :parse
)
if "%~1"=="--tool" (
    set BUILD_TOOL=%~2
    shift
    shift
    goto :parse
)
if "%~1"=="--help" goto :help
shift
goto :parse

:run
echo Configuration:
echo - Test Type: %TEST_TYPE%
echo - Build Tool: %BUILD_TOOL%
echo.

REM Check if Appium server is running
echo Checking Appium server...
curl -s http://localhost:4723/wd/hub/status >nul 2>&1
if errorlevel 1 (
    echo WARNING: Appium server may not be running on localhost:4723
    echo Please start Appium server before running tests:
    echo   appium --port 4723
    echo.
    pause
    goto :end
) else (
    echo ✓ Appium server is running
    echo.
)

echo Starting iOS tests...
echo ========================================

REM Run tests based on build tool
if "%BUILD_TOOL%"=="gradle" (
    if "%TEST_TYPE%"=="sample-test" (
        call gradlew sampleTest
    ) else if "%TEST_TYPE%"=="sample-local-test" (
        call gradlew sampleLocalTest
    ) else (
        call gradlew test
    )
) else (
    REM Default to Maven
    mvn clean test -P %TEST_TYPE%
)

echo.
echo ========================================
echo Test execution completed!
echo.
echo Check the console output above for test results.
echo TestNG reports are available in target/surefire-reports/
echo.

goto :end

:help
echo.
echo iOS TestNG Appium Test Runner
echo.
echo Usage: run-tests.bat [options]
echo.
echo Options:
echo   --test ^<type^>        Test type: sample-test, sample-local-test (default: sample-test)
echo   --tool ^<tool^>        Build tool: maven, gradle (default: maven)
echo   --help               Show this help message
echo.
echo Examples:
echo   run-tests.bat                                    # Run basic test with Maven
echo   run-tests.bat --test sample-local-test           # Run local test with Maven
echo   run-tests.bat --tool gradle                      # Run basic test with Gradle
echo   run-tests.bat --test sample-local-test --tool gradle  # Run local test with Gradle
echo.
echo Prerequisites:
echo   1. Appium server running on localhost:4723
echo   2. iOS Simulator available (for local testing)
echo   3. BrowserStack credentials set (for cloud testing)
echo.

:end
pause
