package com.browserstack;

import java.net.URL;

import org.openqa.selenium.MutableCapabilities;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;

/**
 * Base test class for iOS Appium tests
 * Similar to BrowserStack's original AppiumTest but enhanced for iOS testing
 */
public class AppiumTest {

    public IOSDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setUp() throws Exception {
        System.out.println("=== Starting iOS Test Setup ===");
        
        // Create XCUITest options for iOS
        XCUITestOptions options = new XCUITestOptions();
        
        // Set iOS capabilities
        options.setPlatformName("iOS");
        options.setPlatformVersion("16.0"); // Adjust based on your simulator
        options.setDeviceName("iPhone 14"); // Adjust based on your simulator
        options.setAutomationName("XCUITest");
        
        // Set app path - using the BStackSampleApp.ipa
        String appPath = System.getProperty("user.dir") + "/BStackSampleApp.ipa";
        options.setApp(appPath);
        
        // Additional capabilities for better stability
        options.setNewCommandTimeout(java.time.Duration.ofSeconds(300));
        options.setNoReset(false);
        options.setFullReset(false);
        
        System.out.println("📱 App Path: " + appPath);
        System.out.println("📱 Device: " + options.getDeviceName().orElse("Default"));
        System.out.println("📱 Platform Version: " + options.getPlatformVersion().orElse("Default"));
        
        // Initialize iOS driver with local Appium server
        driver = new IOSDriver(new URL("http://127.0.0.1:4723/wd/hub"), options);
        
        System.out.println("✓ iOS Driver initialized successfully with BStackSampleApp");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() throws Exception {
        System.out.println("=== Starting iOS Test Teardown ===");
        
        if (driver != null) {
            driver.quit();
            System.out.println("✓ iOS Driver quit successfully");
        }
    }

    /**
     * Get the current iOS driver instance
     * @return IOSDriver instance
     */
    protected IOSDriver getIOSDriver() {
        return this.driver;
    }
}
