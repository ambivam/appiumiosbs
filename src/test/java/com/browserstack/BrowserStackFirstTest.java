package com.browserstack;

import org.testng.Assert;
import org.testng.annotations.Test;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;

import java.time.Duration;

/**
 * BrowserStack iOS First Test - Uses BrowserStack cloud for execution
 * Extends BrowserStackAppiumTest for BrowserStack-specific configuration
 */
public class BrowserStackFirstTest extends BrowserStackAppiumTest {

    @Test(description = "Basic iOS app interaction test on BrowserStack")
    public void testBasicIOSInteractionOnBrowserStack() throws Exception {
        System.out.println("🧪 Starting BrowserStack iOS Basic Interaction Test");
        
        try {
            // Wait for and click Text Button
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

            // Wait for processing
            Thread.sleep(5000);

            // Verify Text Output
            System.out.println("📱 Looking for Text Output element...");
            WebElement textOutput = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Text Output")));

            String actualText = textOutput.getText();
            System.out.println("📋 Retrieved text: " + actualText);
            
            Assert.assertEquals(actualText, testText, "Text output should match input");
            System.out.println("✅ BrowserStack iOS test passed - Text verification successful");
            
        } catch (Exception e) {
            System.out.println("❌ BrowserStack iOS test failed: " + e.getMessage());
            System.out.println("🔗 Check BrowserStack dashboard for detailed logs and video");
            throw e;
        }
    }

    @Test(description = "iOS app navigation test on BrowserStack", priority = 2)
    public void testIOSNavigationOnBrowserStack() throws Exception {
        System.out.println("🧪 Starting BrowserStack iOS Navigation Test");
        
        try {
            // Test multiple interactions to verify app stability on BrowserStack
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            
            // First interaction
            WebElement textButton = wait.until(
                ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Text Button")));
            textButton.click();
            System.out.println("✓ First navigation successful");
            
            // Wait and verify we're on the correct screen
            Thread.sleep(2000);
            
            // Try to find input field to confirm navigation
            WebElement textInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("Text Input")));
            Assert.assertTrue(textInput.isDisplayed(), "Text input should be visible after navigation");
            
            System.out.println("✅ BrowserStack iOS navigation test passed");
            
        } catch (Exception e) {
            System.out.println("❌ BrowserStack iOS navigation test failed: " + e.getMessage());
            System.out.println("🔗 Check BrowserStack dashboard for detailed logs and video");
            throw e;
        }
    }
}
