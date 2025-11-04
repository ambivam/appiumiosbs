package com.browserstack.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Configuration Manager for BrowserStack properties
 */
public class ConfigManager {
    private Properties properties;
    private static ConfigManager instance;

    private ConfigManager() {
        loadProperties();
    }

    public static ConfigManager getInstance() {
        if (instance == null) {
            instance = new ConfigManager();
        }
        return instance;
    }

    private void loadProperties() {
        properties = new Properties();
        try (InputStream input = getClass().getClassLoader().getResourceAsStream("browserstack.properties")) {
            if (input == null) {
                System.out.println("Sorry, unable to find browserstack.properties");
                return;
            }
            properties.load(input);
            System.out.println("✓ BrowserStack configuration loaded successfully");
        } catch (IOException e) {
            System.out.println("❌ Error loading browserstack.properties: " + e.getMessage());
            throw new RuntimeException("Failed to load configuration", e);
        }
    }

    public String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Property '" + key + "' not found in browserstack.properties");
        }
        return value;
    }

    public String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    // BrowserStack specific getters
    public String getBrowserStackUsername() {
        return getProperty("browserstack.username");
    }

    public String getBrowserStackAccessKey() {
        return getProperty("browserstack.accesskey");
    }

    public String getBrowserStackHubUrl() {
        return getProperty("browserstack.hub.url");
    }

    public String getIOSAppUrl() {
        return getProperty("browserstack.ios.app.url");
    }

    public String getIOSDevice() {
        return getProperty("browserstack.ios.device");
    }

    public String getIOSOSVersion() {
        return getProperty("browserstack.ios.os.version");
    }

    public String getProject() {
        return getProperty("browserstack.project");
    }

    public String getBuild() {
        String build = getProperty("browserstack.build");
        // Replace timestamp placeholder
        return build.replace("${timestamp}", String.valueOf(System.currentTimeMillis()));
    }

    public boolean isDebugEnabled() {
        return Boolean.parseBoolean(getProperty("browserstack.debug", "false"));
    }

    public boolean isVideoEnabled() {
        return Boolean.parseBoolean(getProperty("browserstack.video", "false"));
    }

    public boolean isNetworkLogsEnabled() {
        return Boolean.parseBoolean(getProperty("browserstack.network.logs", "false"));
    }

    public boolean isLocalEnabled() {
        return Boolean.parseBoolean(getProperty("browserstack.local", "false"));
    }

    public boolean isRealMobile() {
        return Boolean.parseBoolean(getProperty("browserstack.ios.real.mobile", "true"));
    }

    public void printConfiguration() {
        System.out.println("\n=== BrowserStack Configuration ===");
        System.out.println("Username: " + getBrowserStackUsername());
        System.out.println("Hub URL: " + getBrowserStackHubUrl());
        System.out.println("Project: " + getProject());
        System.out.println("Build: " + getBuild());
        System.out.println("iOS App URL: " + getIOSAppUrl());
        System.out.println("iOS Device: " + getIOSDevice());
        System.out.println("iOS OS Version: " + getIOSOSVersion());
        System.out.println("Debug: " + isDebugEnabled());
        System.out.println("Video: " + isVideoEnabled());
        System.out.println("Real Mobile: " + isRealMobile());
        System.out.println("================================\n");
    }
}
