package qtriptest.utils;

import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import static qtriptest.SeleniumWrapper.*;


public class SeleniumUtils {

    final static String screenshotPath = System.getProperty("user.dir")+
    File.separator+"reports";

    public static void clickOnElement(WebElement elementToClick){
        elementToClick.click();
        //click(elementToClick, driver);
    }

    public static void enterText(WebElement element, String text){
        clickOnElement(element);
        element.sendKeys(text);
    }

    public static boolean checkPageTransition(RemoteWebDriver driver, String pageEndpoint, WebElement form,String formTitle){
        return 
            driver.getCurrentUrl().contains(pageEndpoint) &&
                form.getText().trim().equals(formTitle);
    }

    public static String capture(RemoteWebDriver driver) throws IOException{
        File sourceFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        File destinationFile = new File(screenshotPath+File.separator+System.currentTimeMillis()+".png");

        String filePath = destinationFile.getAbsolutePath();
        FileUtils.copyFile(sourceFile, destinationFile);
        System.out.println("Screenshot placed in :: "+filePath);
        return filePath;
    }

    public static void waitForElementVisibility(RemoteWebDriver driver, WebElement element){
        try{
                WebDriverWait wait = new WebDriverWait(driver, 15);
                wait.until(ExpectedConditions.visibilityOf(element));
        }catch(WebDriverException we){
                we.printStackTrace();
        }
    }

    public static void pause(long time){
            try{

                Thread.sleep(time);
            }catch(InterruptedException ie){
                    ie.printStackTrace();
            }
        }
    
}
