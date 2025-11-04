package com.browserstack;

import org.testng.Assert;
import org.testng.annotations.Test;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;

import java.time.Duration;

/**
 * iOS First Test - Based on BrowserStack's FirstTest.java
 * Demonstrates basic iOS app interaction patterns
 */
public class FirstTest extends AppiumTest {

    @Test(description = "Basic iOS app interaction test")
    public void test() throws Exception {
        System.out.println("🧪 Starting iOS Basic Interaction Test");
        
        try {
            // Wait for and click Text Button (similar to BrowserStack example)
            System.out.println("📱 Looking for Text Button element...");
            WebElement textButton = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Text Button")));
            textButton.click();
            System.out.println("✓ Clicked Text Button");

            // Wait for and interact with Text Input
            System.out.println("📱 Looking for Text Input element...");
            WebElement textInput = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Text Input")));
            String testText = "hello@browserstack.com";
            textInput.sendKeys(testText + "\n");
            System.out.println("✓ Entered text: " + testText);

            // Wait for processing (similar to original)
            Thread.sleep(5000);

            // Verify Text Output
            System.out.println("📱 Looking for Text Output element...");
            WebElement textOutput = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Text Output")));

            String actualText = textOutput.getText();
            System.out.println("📋 Retrieved text: " + actualText);
            
            Assert.assertEquals(actualText, testText, "Text output should match input");
            System.out.println("✅ Test passed - Text verification successful");
            
        } catch (Exception e) {
            System.out.println("❌ Test failed: " + e.getMessage());
            throw e;
        }
    }
}
