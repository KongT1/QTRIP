package qtriptest.tests;

import qtriptest.DP;
import qtriptest.DriverSingleton;
import qtriptest.pages.AdventureDetailsPage;
import qtriptest.pages.AdventurePage;
import qtriptest.pages.HistoryPage;
import qtriptest.pages.HomePage;
import qtriptest.pages.LoginPage;
import qtriptest.pages.RegisterPage;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class testCase_04 extends BaseTest {

    RemoteWebDriver driver;
    LoginPage loginPage;
    HistoryPage historyPage;
    AdventureDetailsPage adventureDetailsPage;
    AdventurePage adventurePage;
    RegisterPage registerPage;
    SoftAssert softAssert;
    HomePage homePage;

    @BeforeClass(alwaysRun = true)
    public void config() throws MalformedURLException{

        // ChromeOptions cOptions=new ChromeOptions();
        // cOptions.addArguments("--no-sandbox");
        // cOptions.addArguments("--disable-gpu");
        // driver=new RemoteWebDriver(new URL("http://localhost:8082/wd/hub"),cOptions);
        // driver.manage().window().maximize();
        // driver.manage().deleteAllCookies();

        // driver=DriverSingleton.getDriver("chrome");
        // driver.get("https://qtripdynamic-qa-frontend.vercel.app/");

        driver=BaseTest.driver;
        

        homePage=new HomePage(driver);
        adventurePage=new AdventurePage(driver);
        registerPage=new RegisterPage(driver);
        loginPage=new LoginPage(driver,registerPage);
        adventureDetailsPage=new AdventureDetailsPage(driver);
        historyPage=new HistoryPage(driver);
    }

    @Test(dataProvider="Data-Provider",dataProviderClass = DP.class,priority = 4,groups = { "Reliability Flow" })
    public void TestCase04(String username,String password,String dataset1,String dataset2,String dataset3) throws Exception{
        softAssert=new SoftAssert();
        List<String> data=Arrays.asList(dataset1,dataset2,dataset3);
        List<String>city=new ArrayList<>();
        homePage.loginUser();
        loginPage.performLogin(username, password,false);
        for(String str:data){
        String[] data1 =str.split(";");
        // String data2[]=dataset2.split(";");
        // String data3[]=dataset3.split(";"); 
        city.add(data1[0]);
       
        softAssert.assertTrue(homePage.searchCityAndGetResult(data1[0]),"city is not displayed");
        homePage.selectCityAndNavigate();
        adventurePage.selectAdventure(data1[1]);
        adventureDetailsPage.bookAdventure(data1[2], data1[3],data1[4]);
        softAssert.assertTrue(adventureDetailsPage.isBookingSuccessful(),"banner not shown");
        adventureDetailsPage.navHome();
        }
        adventureDetailsPage.navReservation();
        softAssert.assertTrue(historyPage.checkDisplayed(city),"All booked adventures not shown");
        homePage.logoutUser();
    }
}
