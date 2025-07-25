package qtriptest.tests;

import qtriptest.DriverSingleton;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import qtriptest.utils.SeleniumUtils;
import static qtriptest.utils.ExtentTestManager.*;

public class BaseTest {
    
    public static RemoteWebDriver driver;

    @BeforeSuite(alwaysRun = true)
    public void initTestSuite() throws MalformedURLException, InterruptedException{
        System.out.println("Here");
        driver = DriverSingleton.getDriver("chrome");
        driver.get("https://qtripdynamic-qa-frontend.vercel.app/");
        // Thread.sleep(20000);
    }

    @BeforeMethod(alwaysRun = true)
    public void beforeEachMethod(Method m){
        startTest(m.getName());
    }

    @AfterMethod(alwaysRun = true)
    public void afterEachMethod(ITestResult iTestResult) throws IOException {
        // Capture final screenshot always
        String finalScreenshotPath = SeleniumUtils.capture(driver);
        attachScreenshotToReport("Final Page Snapshot", finalScreenshotPath);
    
        //Log result-specific status
        if (iTestResult.getStatus() == ITestResult.SUCCESS) {
            logPass("Test Step is Passed!");
        } else if (iTestResult.getStatus() == ITestResult.FAILURE) {
            logErrorWithScreenshot(iTestResult.getThrowable().getMessage(), finalScreenshotPath);
        } else {
            logSkip("Skipped the test step!!!");
        }
    }
    

    @AfterSuite(alwaysRun = true)
    public void afterTestCompletion(){
        driver.quit();
        endTestAndFlush();
    }
}
