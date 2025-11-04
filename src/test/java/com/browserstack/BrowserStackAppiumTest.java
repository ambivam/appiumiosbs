package com.browserstack;

import com.browserstack.config.ConfigManager;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/**
 * BrowserStack specific test class for iOS Appium tests
 * Uses configuration from browserstack.properties
 */
public class BrowserStackAppiumTest {

    public IOSDriver driver;
    private ConfigManager config;

    @BeforeMethod(alwaysRun = true)
    public void setUp() throws Exception {
        System.out.println("=== Starting BrowserStack iOS Test Setup ===");
        
        // Load configuration
        config = ConfigManager.getInstance();
        config.printConfiguration();
        
        // Create XCUITest options for iOS
        XCUITestOptions options = new XCUITestOptions();
        
        // Set BrowserStack credentials using the correct format
        Map<String, Object> bstackOptions = new HashMap<>();
        bstackOptions.put("userName", config.getBrowserStackUsername());
        bstackOptions.put("accessKey", config.getBrowserStackAccessKey());
        bstackOptions.put("projectName", config.getProject());
        bstackOptions.put("buildName", config.getBuild());
        bstackOptions.put("sessionName", "iOS Test - " + this.getClass().getSimpleName());
        bstackOptions.put("debug", config.isDebugEnabled());
        bstackOptions.put("video", config.isVideoEnabled());
        bstackOptions.put("networkLogs", config.isNetworkLogsEnabled());
        bstackOptions.put("consoleLogs", "errors");
        bstackOptions.put("local", config.isLocalEnabled());
        bstackOptions.put("appiumVersion", "2.0.1");
        
        options.setCapability("bstack:options", bstackOptions);
        
        // Set iOS capabilities
        options.setPlatformName("iOS");
        options.setPlatformVersion(config.getIOSOSVersion());
        options.setDeviceName(config.getIOSDevice());
        options.setAutomationName("XCUITest");
        options.setCapability("browserstack.realMobile", config.isRealMobile());
        
        // Set app - your uploaded BrowserStack app URL
        options.setApp(config.getIOSAppUrl());
        
        // Timeout settings
        options.setNewCommandTimeout(java.time.Duration.ofSeconds(300));
        options.setCapability("browserstack.idleTimeout", 300);
        
        // Additional capabilities for stability
        options.setCapability("acceptSslCerts", true);
        options.setCapability("browserstack.timezone", "UTC");
        
        System.out.println("📱 Connecting to BrowserStack...");
        System.out.println("📱 App: " + config.getIOSAppUrl());
        System.out.println("📱 Device: " + config.getIOSDevice());
        System.out.println("📱 OS Version: " + config.getIOSOSVersion());
        
        // Initialize iOS driver with BrowserStack
        driver = new IOSDriver(new URL(config.getBrowserStackHubUrl()), options);
        
        System.out.println("✅ BrowserStack iOS Driver initialized successfully");
        System.out.println("🔗 BrowserStack Session: " + driver.getSessionId());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() throws Exception {
        System.out.println("=== Starting BrowserStack iOS Test Teardown ===");
        
        if (driver != null) {
            System.out.println("🔗 BrowserStack Session ID: " + driver.getSessionId());
            System.out.println("📊 View test results at: https://app-automate.browserstack.com/dashboard");
            
            driver.quit();
            System.out.println("✅ BrowserStack iOS Driver quit successfully");
        }
    }

    /**
     * Get the current iOS driver instance
     * @return IOSDriver instance
     */
    protected IOSDriver getIOSDriver() {
        return this.driver;
    }

    /**
     * Get configuration manager instance
     * @return ConfigManager instance
     */
    protected ConfigManager getConfig() {
        return this.config;
    }
}
