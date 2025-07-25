package qtriptest.utils;

import java.io.File;
import com.relevantcodes.extentreports.ExtentReports;

public class ExtentManager {
    private static ExtentReports extentReport=null;

    private final static String Report_Path=System.getProperty("user.dir")+File.separator+"reports"+File.separator+"QTripAutomationTest.html";
    private final static String configPath = System.getProperty("user.dir") + File.separator + "extent_customization_configs.xml";



    public static synchronized ExtentReports getExtentReports(){
        if(extentReport==null){
            extentReport=new ExtentReports(Report_Path,true);
            extentReport.loadConfig(new File(configPath));
        }
        return extentReport;
    }
}
