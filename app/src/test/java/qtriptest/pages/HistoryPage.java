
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


public class HistoryPage {

    RemoteWebDriver driver;
    String transactionId;
    public HistoryPage(RemoteWebDriver driver){
        this.driver=driver;
        PageFactory.initElements(new AjaxElementLocatorFactory(driver,10),this);
    }

    @FindBy(id="no-reservation-banner")
    private WebElement noReservationBanner;
    @FindBy(css="#reservation-table>tr")
    private List<WebElement> reservationTableRecord;
    @FindBy(xpath="//tbody[@id='reservation-table']/tr/td[2]")
    private List<WebElement> cityCells; 

    @FindBy(xpath="//*[@id='no-reservation-banner']/a")
    private WebElement homeLink;

    public boolean trackIdAndCancel() throws Exception{
        pause(2000);

        for(WebElement eachRecord:reservationTableRecord){
            transactionId=eachRecord.findElement(By.cssSelector("th")).getText().trim();
           // transactionId=findElementWithRetry(eachRecord,By.cssSelector("th"),3).getText().trim();
            System.out.println("Transaction ID is:"+transactionId);

            eachRecord.findElement(By.cssSelector(".cancel-button")).click();
            //click(eachRecord.findElement(By.cssSelector(".cancel-button")), driver);
            //click(findElementWithRetry(eachRecord,By.cssSelector(".cancel-button"),3),driver);
            pause(3000);

            
        }

        driver.navigate().refresh();
        waitForElementVisibility(driver,noReservationBanner);
        boolean status= noReservationBanner.isDisplayed();
        homeLink.click();
        //click(homeLink, driver);
        return status;

    }

    public boolean checkDisplayed(List<String> str){
        int i=0;
       // boolean status=true;
        for(String citi:str){
            String cityStr=cityCells.get(i).getText().trim();
            if(!str.contains(cityStr)){
                return false;
            }
        }
        return true;
    }
    

    

}