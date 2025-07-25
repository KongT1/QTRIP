package qtriptest.tests;

import qtriptest.DP;
import qtriptest.DriverSingleton;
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


public class testCase_01 extends BaseTest {

    RemoteWebDriver driver;
    HomePage homePage;
    RegisterPage registerPage;
    LoginPage loginPage;
    SoftAssert softAssert;
    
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
        registerPage=new RegisterPage(driver);
        loginPage=new LoginPage(driver,registerPage);
        
        
}

    @Test(dataProvider="Data-Provider",dataProviderClass = DP.class,priority = 1,groups = { "Login Flow" })
    public void TestCase01(String username,String password) throws InterruptedException{
        softAssert=new SoftAssert();
        // String userEmail="testuser@gmail.com";
        // String password="Test@123";
        // String confirmPassword="Test@123";
        softAssert.assertTrue(homePage.isRegiterButtonVisible(),"Register Button Failed");
        
        homePage.navigateToRegister();
        softAssert.assertTrue(registerPage.isRegisterPageNavigateionSucceded(),"Register page Navigation Failed");
    
        registerPage.onBoardNewUser(username, password, password,true);

        softAssert.assertTrue(loginPage.isLoginPageNavigationSucceded(),"Login page not Shown");

        loginPage.performLogin(username, password,true);

        softAssert.assertTrue(homePage.isLogoutVisible());
        homePage.logoutUser();

        softAssert.assertAll();
    }

    }
