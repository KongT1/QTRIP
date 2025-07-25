package qtriptest.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import static qtriptest.utils.SeleniumUtils.*;
import static qtriptest.SeleniumWrapper.*;

public class LoginPage {

    RemoteWebDriver driver;
    RegisterPage registerPage;
    private static String loginEndPoint = "/pages/login";
    // private static final String LOGIN_PAGE_ENDPOINT="/pages/login/";

    public LoginPage(RemoteWebDriver driver,RegisterPage registerPage){
        PageFactory.initElements(new AjaxElementLocatorFactory(driver,10),this);
        this.driver=driver;
        this.registerPage=registerPage;
    }

    @FindBy(xpath = "//h2[text()='Login']")
    WebElement loginHead;

    // @FindBy(xpath = "//h2[normalize-space(text())='Login']")
    // private WebElement loginFormTitle;

    @FindBy(name="email")
    private WebElement emailToLoginTextBox;

    @FindBy(name="password")
    private WebElement passwordToLoginTextBox;

    @FindBy(xpath="//button[normalize-space(text())='Login to QTrip']")
    private WebElement loginButton;

    public boolean isLoginPageNavigationSucceded() throws InterruptedException{
        Thread.sleep(3000);
        return driver.getCurrentUrl().contains(loginEndPoint) && loginHead.getText().equals("Login");
        // pause(4000);
        // return checkPageTransition(driver,LOGIN_PAGE_ENDPOINT, loginFormTitle,"Login");
    }

    public void performLogin(String username,String password,boolean isDynamic){
        if(isDynamic){
            username=registerPage.dynamicUser;
        }
        enterText(emailToLoginTextBox,username);
        enterText(passwordToLoginTextBox,password);
        clickOnElement(loginButton);
        pause(3000);
    }
}
