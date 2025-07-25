package qtriptest.tests;

import qtriptest.DP;
import qtriptest.DriverSingleton;
import qtriptest.pages.AdventurePage;
import qtriptest.pages.HomePage;
import qtriptest.pages.LoginPage;
import qtriptest.pages.RegisterPage;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;



public class testCase_02 extends BaseTest {

    RemoteWebDriver driver;
    HomePage homePage;
    AdventurePage adventurePage;
    SoftAssert softAssert;
    
    @BeforeClass(alwaysRun = true)
    public void config() throws MalformedURLException{

        // ChromeOptions cOptions=new ChromeOptions();
        // cOptions.addArguments("--no-sandbox");
        // cOptions.addArguments("--disable-gpu");
        // driver=new RemoteWebDriver(new URL("http://localhost:8082/wd/hub"),cOptions);
        // driver.manage().window().maximize();
        // driver.manage().deleteAllCookies();
        //  driver=DriverSingleton.getDriver("chrome");

        // driver.get("https://qtripdynamic-qa-frontend.vercel.app/");

        driver=BaseTest.driver;

        homePage=new HomePage(driver);
        adventurePage=new AdventurePage(driver);
        
        
        
}

@Test(dataProvider="Data-Provider",dataProviderClass = DP.class,priority = 2,groups = { "Search and Filter flow" })
public void TestCase02(String city,String category,String duration, String filtervalue,String unfilterValue ) throws InterruptedException, IOException{
    softAssert=new SoftAssert();

    softAssert.assertTrue(homePage.searchCityAndGetResult("noSuchCity"),"No match found mssg not shown"); 

    softAssert.assertTrue(homePage.searchCityAndGetResult(city),"city is not displayed");
    homePage.selectCityAndNavigate();
    adventurePage.selectFilterValue(duration,"duration");

    softAssert.assertTrue(adventurePage.checkDuration(duration),"Wrong duration result found");

    adventurePage.selectFilterValue(category, "category");

    softAssert.assertTrue(adventurePage.checkCategory(category),"Wrong category result found");

    int val=adventurePage.getResultCount(false);
    int expval=Integer.parseInt(filtervalue);
    softAssert.assertEquals(val,expval,"Fileterd value count not matching");

    val=adventurePage.getResultCount(true);
    expval=Integer.parseInt(unfilterValue);
    softAssert.assertEquals(val,expval,"Unfileterd value count not matching");

    adventurePage.home();

    softAssert.assertAll();
    


}
}


