package qtriptest.pages;

import java.io.IOException;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.Select;
import static qtriptest.utils.SeleniumUtils.*;
import static qtriptest.SeleniumWrapper.*;

public class AdventureDetailsPage {

   // String transactionId;
    RemoteWebDriver driver;

    public AdventureDetailsPage(RemoteWebDriver driver){

        this.driver=driver;
        PageFactory.initElements(new AjaxElementLocatorFactory(driver,10),this);


    }

    @FindBy(xpath="//input[@name='name']")
    private WebElement bookingNameTextBox;
    @FindBy(name="date")
    private WebElement bookingDateTextBox;
    @FindBy(name="person")
    private WebElement personCountTextBox;
    @FindBy(className="reserve-button")
    private WebElement reserveButton;
    @FindBy(id="reservation-person-cost")
    private WebElement reservationPersonCost;
    @FindBy(id="reservation-cost")
    private WebElement reservationCost;
    @FindBy(id="reserved-banner")
    private WebElement reservedBannerLabel;
    @FindBy(xpath="//a[normalize-space(text())='Home']")
    private WebElement homeButton;
  
    @FindBy(xpath="//a[normalize-space(text())='Reservations']")
    private WebElement reseravtionNav;
    
    public boolean reservationCostCalc(int headcount){
       personCountTextBox.sendKeys(String.valueOf(headcount)); 
       //sendKeys(personCountTextBox,String.valueOf(headcount));
       int perPersonCost=Integer.parseInt(reservationPersonCost.getText().trim().replace("₹","").split(" per head")[0]);
        int totalCost=Integer.parseInt(reservationCost.getText().trim().replaceAll("₹",""));

        return (perPersonCost*headcount)==totalCost;
    }

   
    public void navReservation() throws IOException{
        reseravtionNav.click();
        //click(reseravtionNav, driver);
        
    }
    public void navHome() throws IOException{
        pause(3000);
        homeButton.click();
        //click(homeButton, driver);

        pause(3000);
        
    }

    public void bookAdventure(String name,String date,String count) throws IOException{
       
        enterText(bookingNameTextBox,name);
        enterText(bookingDateTextBox,date);
        enterText(personCountTextBox,count);
        // bookingNameTextBox.click();
        // bookingNameTextBox.sendKeys(name);
        // bookingDateTextBox.click();
        // bookingDateTextBox.sendKeys(date);
        // personCountTextBox.click();
        // personCountTextBox.sendKeys(count);
        reserveButton.click();
        ///click(reserveButton, driver);
        pause(3000);
    }
    public boolean isBookingSuccessful(){
        if(reservedBannerLabel.isDisplayed()){
            return true;
        }
        return false;
    }

}