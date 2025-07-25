package qtriptest.pages;

import static qtriptest.utils.SeleniumUtils.*;
import java.util.UUID;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import static qtriptest.SeleniumWrapper.*;

public class RegisterPage {

    RemoteWebDriver driver;
    public String dynamicUser;
    private static final String REGISTER_PAGE_ENDPOINT="/pages/register/";

    public RegisterPage(RemoteWebDriver driver){
        PageFactory.initElements(new AjaxElementLocatorFactory(driver,10),this);
        this.driver=driver;
    }

    @FindBy(css = ".formtitle:nth-child(1)")
    private WebElement registerFormTitle;

    @FindBy(name="email")
    private WebElement userEmailTextBox;

    @FindBy(name="password")
    private WebElement passwordTextBox;

    @FindBy(name="confirmpassword")
    private WebElement confirmPasswordTextBox;

    @FindBy(xpath="//button[normalize-space(text())='Register Now']")
    private WebElement registerNowButton;

    public boolean isRegisterPageNavigateionSucceded(){
       return checkPageTransition(driver, REGISTER_PAGE_ENDPOINT, registerFormTitle,"Register");
    }

    public void onBoardNewUser(String userEmail,String password,String confirmPassword,boolean isDynamic){

        if(isDynamic){
            userEmail=String.format("testuser_%s@gmail.com",UUID.randomUUID());
            dynamicUser=userEmail;
        }
        enterText(userEmailTextBox,userEmail);
        enterText(passwordTextBox, password);
        enterText(confirmPasswordTextBox,confirmPassword);
        clickOnElement(registerNowButton);
        
    }
}
