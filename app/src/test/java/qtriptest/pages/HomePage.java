package qtriptest.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import static qtriptest.utils.SeleniumUtils.*;
import java.io.IOException;
import static qtriptest.SeleniumWrapper.*;

public class HomePage {

    RemoteWebDriver driver;

    public HomePage(RemoteWebDriver driver){
        this.driver=driver;
        PageFactory.initElements(new AjaxElementLocatorFactory(driver,10),this);

    }

    @FindBy(xpath="//a[normalize-space(text())='Register']")
    private WebElement registerButton;

    @FindBy(xpath = "//div[normalize-space(text())='Logout']")
    private WebElement logoutButton;

    @FindBy(css="#autocomplete")
    private WebElement searchTextBox;

    @FindBy(css="#results")
    private WebElement searchResultText;

    @FindBy(xpath="//a[normalize-space(text())='Login Here']")
    private WebElement loginButton;

    public boolean isRegiterButtonVisible(){
        pause(5000);

        return registerButton.isDisplayed()&&registerButton.isEnabled();
    }

    public void navigateToRegister(){
        clickOnElement(registerButton);
    }

    public boolean isLogoutVisible(){

        waitForElementVisibility(driver,logoutButton);
        return logoutButton.getText().equals("Logout");
    }
    public void logoutUser(){
        clickOnElement(logoutButton);
    }
    public void loginUser(){
        pause(1000);
        clickOnElement(loginButton);
        
    }

    public boolean searchCityAndGetResult(String cityToSearch) throws IOException{
        //driver.navigate().refresh();
        pause(3000);
        searchTextBox.click();
        //click(searchTextBox, driver);
        searchTextBox.clear();
        searchTextBox.sendKeys(cityToSearch);
        //sendKeys(searchTextBox,cityToSearch);
        pause(4000);
        return searchResultText.getText().toLowerCase().equalsIgnoreCase("No City found") 
                || searchResultText.getText().toLowerCase().equalsIgnoreCase(cityToSearch) ;
        
    }

    public void selectCityAndNavigate() throws IOException{

        searchResultText.click();
        //click(searchResultText, driver);
    }

    
}
