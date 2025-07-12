package qtriptest.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import static qtriptest.utils.SeleniumUtils.*;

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

    public String searchCityAndGetResult(String cityToSearch){
        
        searchTextBox.click();
        searchTextBox.clear();
        searchTextBox.sendKeys(cityToSearch);
        pause(200);
        return searchResultText.getText().toLowerCase();
    }

    public void selectCityAndNavigate(){
        searchResultText.click();
    }

    
}
