package qtriptest.utils;

import java.util.HashMap;
import java.util.Map;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

public class ExtentTestManager {

    

   

    private static ExtentReports extentReports=ExtentManager.getExtentReports();
    private static Map<Object,Object> extentTestMap=new HashMap<>();

    public static ExtentTest startTest(String testName){
        ExtentTest extentTest=extentReports.startTest(testName);
        extentTestMap.put(Thread.currentThread().getId(),extentTest);
        return extentTest;
    }

    public static ExtentTest getExtentTest(){
        return (ExtentTest) extentTestMap.get(Thread.currentThread().getId());
    }
    public static void logInfo(String info){
        getExtentTest().log(LogStatus.INFO,info);
    }
    public static void logPass(String details){
        getExtentTest().log(LogStatus.PASS,details);
    }
    public static void logFail(String details){
        getExtentTest().log(LogStatus.FAIL, details);
    }

    public static void logSkip (String details){
        getExtentTest().log(LogStatus.SKIP, details);
    }

    public static void logErrorWithScreenshot(String errorDetails, String errorScreenShotPath){
        logInfo(
            "StackTrace results: "+errorDetails
        );

        getExtentTest().log(LogStatus.FAIL, getExtentTest().addScreenCapture(errorScreenShotPath));
    }
    public static void attachScreenshotToReport(String title, String imagePath) {
        getExtentTest().log(LogStatus.INFO, title + getExtentTest().addScreenCapture(imagePath));
    }

    
    public static void endTestAndFlush(){
        extentReports.endTest(getExtentTest());
        extentReports.flush();
        
    }

}
