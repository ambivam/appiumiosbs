#!/bin/bash

echo "========================================"
echo "iOS TestNG Appium Test Runner"
echo "========================================"
echo

# Set default values
TEST_TYPE="sample-test"
BUILD_TOOL="maven"

# Parse command line arguments
while [[ $# -gt 0 ]]; do
    case $1 in
        --test)
            TEST_TYPE="$2"
            shift 2
            ;;
        --tool)
            BUILD_TOOL="$2"
            shift 2
            ;;
        --help)
            show_help
            exit 0
            ;;
        *)
            echo "Unknown option: $1"
            show_help
            exit 1
            ;;
    esac
done

show_help() {
    echo
    echo "iOS TestNG Appium Test Runner"
    echo
    echo "Usage: ./run-tests.sh [options]"
    echo
    echo "Options:"
    echo "  --test <type>        Test type: sample-test, sample-local-test (default: sample-test)"
    echo "  --tool <tool>        Build tool: maven, gradle (default: maven)"
    echo "  --help               Show this help message"
    echo
    echo "Examples:"
    echo "  ./run-tests.sh                                    # Run basic test with Maven"
    echo "  ./run-tests.sh --test sample-local-test           # Run local test with Maven"
    echo "  ./run-tests.sh --tool gradle                      # Run basic test with Gradle"
    echo "  ./run-tests.sh --test sample-local-test --tool gradle  # Run local test with Gradle"
    echo
    echo "Prerequisites:"
    echo "  1. Appium server running on localhost:4723"
    echo "  2. iOS Simulator available (for local testing)"
    echo "  3. BrowserStack credentials set (for cloud testing)"
    echo
}

# Check if help was requested
if [[ "$1" == "--help" ]]; then
    show_help
    exit 0
fi

echo "Configuration:"
echo "- Test Type: $TEST_TYPE"
echo "- Build Tool: $BUILD_TOOL"
echo

# Check if Appium server is running
echo "Checking Appium server..."
if curl -s http://localhost:4723/wd/hub/status > /dev/null 2>&1; then
    echo "✓ Appium server is running"
    echo
else
    echo "WARNING: Appium server may not be running on localhost:4723"
    echo "Please start Appium server before running tests:"
    echo "  appium --port 4723"
    echo
    read -p "Press Enter to continue anyway or Ctrl+C to exit..."
fi

echo "Starting iOS tests..."
echo "========================================"

# Run tests based on build tool
if [[ "$BUILD_TOOL" == "gradle" ]]; then
    if [[ "$TEST_TYPE" == "sample-test" ]]; then
        ./gradlew sampleTest
    elif [[ "$TEST_TYPE" == "sample-local-test" ]]; then
        ./gradlew sampleLocalTest
    else
        ./gradlew test
    fi
else
    # Default to Maven
    mvn clean test -P "$TEST_TYPE"
fi

echo
echo "========================================"
echo "Test execution completed!"
echo
echo "Check the console output above for test results."
echo "TestNG reports are available in target/surefire-reports/"
echo
