package qtriptest;

import java.io.IOException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SeleniumWrapper {

    public static boolean click(WebElement elementToClick, WebDriver driver) throws IOException {
        try {
            if (elementToClick.isDisplayed()) {
                // Scroll the element into view using JavaScript
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", elementToClick);
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", elementToClick);
                
                // Perform the click
               // elementToClick.click();
                return true;
            } else {
                System.out.println("Element is not displayed or is null.");
                return false;
            }
        } catch (Exception e) {
            System.out.println("Exception while clicking the element: " + e.getMessage());
            return false;
        }
    }

    public static boolean sendKeys(WebElement inputBox, String keysToSend) {
        try {
            if (inputBox.isDisplayed()) {
                inputBox.clear(); // Clear any pre-existing text
                inputBox.sendKeys(keysToSend+Keys.ENTER); // Type the new text
                return true;
            } else {
                System.out.println("Input box is not displayed or is null.");
                return false;
            }
        } catch (Exception e) {
            System.out.println("Exception while sending keys: " + e.getMessage());
            return false;
        }
    }
    
    public static boolean navigate(WebDriver driver, String url) {
        try {
            if ( url.isEmpty()) {
                System.out.println("URL is invalid.");
                return false;
            }
    
            String currentUrl = driver.getCurrentUrl();
    
            if (!currentUrl.equalsIgnoreCase(url)) {
                driver.navigate().to(url);
                return true;
            } else {
                System.out.println("Already on the desired URL: " + url);
                return true; // Considered successful as no navigation needed
            }
    
        } catch (Exception e) {
            System.out.println("Exception during navigation: " + e.getMessage());
            return false;
        }
    }
    
    public static WebElement findElementWithRetry1(WebDriver driver, By by, int retryCount) throws Exception {
        int attempts = 0;
        while (attempts < retryCount) {
            try {
                WebElement element = driver.findElement(by);
                if (element.isDisplayed()) {
                    return element;
                }
            } catch (Exception e) {
                // Optional: Log retry attempt
                System.out.println("Attempt " + (attempts + 1) + " failed: " + e.getMessage());
            }
            
            // Wait before retrying
            Thread.sleep(1000); // 1 second wait between retries
            attempts++;
        }
    
        throw new Exception("Element not found after " + retryCount + " attempts using locator: " + by.toString());
    }

    public static WebElement findElementWithRetry(WebElement parent, By by, int retryCount) throws Exception {
        int attempts = 0;
        while (attempts < retryCount) {
            try {
                WebElement element = parent.findElement(by);
                if (element.isDisplayed()) {
                    return element;
                }
            } catch (Exception e) {
                System.out.println("Attempt " + (attempts + 1) + " failed: " + e.getMessage());
            }
            Thread.sleep(1000);
            attempts++;
        }
        throw new Exception("Element not found in parent after " + retryCount + " attempts.");
    }
    
    
    
}
