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
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;


public class testCase_03 extends BaseTest {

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

    @Test(dataProvider="Data-Provider",dataProviderClass = DP.class,priority =3,groups = { "Booking and Cancellation Flow" })
    public void TestCase03(String username,String password,String city,String adventure,String name,String date,String count) throws Exception{
        softAssert=new SoftAssert();  
        homePage.loginUser();
        loginPage.performLogin(username, password,false);
        softAssert.assertTrue(homePage.searchCityAndGetResult(city),"city is not displayed");
        homePage.selectCityAndNavigate();
        adventurePage.selectAdventure(adventure);
        adventureDetailsPage.bookAdventure(name, date, count);
        softAssert.assertTrue(adventureDetailsPage.isBookingSuccessful(),"banner not shown");
        adventureDetailsPage.navReservation();
        softAssert.assertTrue(historyPage.trackIdAndCancel());
        homePage.logoutUser();
        
}
}




