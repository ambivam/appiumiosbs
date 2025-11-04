package com.browserstack;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import org.apache.commons.io.FileUtils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;

import java.time.Duration;

/**
 * iOS Local Test - Based on BrowserStack's LocalTest.java
 * Demonstrates BrowserStack Local testing patterns for iOS
 */
public class LocalTest extends AppiumTest {

    @Test(description = "iOS BrowserStack Local connectivity test")
    public void test() throws Exception {
        System.out.println("🧪 Starting iOS BrowserStack Local Test");
        
        try {
            // Click on BrowserStack Local test button
            System.out.println("📱 Looking for BrowserStack Local test button...");
            WebElement testButton = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("TestBrowserStackLocal")));
            testButton.click();
            System.out.println("✓ Clicked BrowserStack Local test button");

            // Wait for result with custom ExpectedCondition (similar to original)
            System.out.println("⏳ Waiting for test result...");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            wait.until(new ExpectedCondition<Boolean>() {
                @Override
                public Boolean apply(WebDriver d) {
                    String result = d.findElement(AppiumBy.accessibilityId("ResultBrowserStackLocal")).getAttribute("value");
                    return result != null && result.length() > 0;
                }
            });

            // Get the result element
            WebElement resultElement = (WebElement) driver.findElement(AppiumBy.accessibilityId("ResultBrowserStackLocal"));
            String resultString = resultElement.getText().toLowerCase();
            System.out.println("📋 Test result: " + resultString);

            // Check if test failed and take screenshot (similar to original)
            if (resultString.contains("not working")) {
                File scrFile = (File) ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                FileUtils.copyFile(scrFile, new File(System.getProperty("user.dir") + "/screenshot.png"));
                System.out.println("📸 Screenshot stored at " + System.getProperty("user.dir") + "/screenshot.png");
                throw new Error("Unexpected BrowserStackLocal test result");
            }

            // Verify successful result (similar to original)
            String expectedString = "Up and running";
            Assert.assertTrue(resultString.contains(expectedString.toLowerCase()),
                    "Expected result to contain: " + expectedString + ", but got: " + resultString);
            
            System.out.println("✅ BrowserStack Local test passed successfully");
            
        } catch (Exception e) {
            System.out.println("❌ Test failed: " + e.getMessage());
            throw e;
        }
    }
}
