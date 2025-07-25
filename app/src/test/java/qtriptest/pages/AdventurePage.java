package qtriptest.pages;

import java.io.IOException;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.Select;
import static qtriptest.utils.SeleniumUtils.*;
import static qtriptest.SeleniumWrapper.*;

public class AdventurePage {

    RemoteWebDriver driver;

    public AdventurePage(RemoteWebDriver driver){
        this.driver=driver;
        PageFactory.initElements(new AjaxElementLocatorFactory(driver,10),this);
    }
    @FindBy(css="#duration-select")
    private WebElement duration;
    @FindBy(css ="#category-select")
    private WebElement cat;

    @FindBy(xpath="//a[normalize-space(text())='Home']")
    private WebElement home;

    @FindBy(xpath="//*[normalize-space(text())='Duration']//following-sibling::p")
    private List<WebElement> elts;

    @FindBy(xpath="//div[normalize-space(text())='Clear']")
    private List<WebElement> clearButton;

    @FindBy(xpath = "//div[@class='category-banner']")
    private List<WebElement> catList;

    @FindBy(css="#search-adventures")
    private WebElement adventureInput;

    @FindBy(xpath="//div[@class='activity-card']/..")
    private List<WebElement> activity;



    public boolean checkForCorrectCityAdventure(String City){
        return driver.getCurrentUrl().split("?city=")[1].equalsIgnoreCase(City);

    }

    public void home() throws IOException{
        home.click();
       // click(home, driver);
        pause(2000);
    }

    public void selectFilterValue(String value,String category){

        if(category.equalsIgnoreCase("duration")){

            Select s=new Select(duration);
            s.selectByVisibleText(value);
        }
        else{

            Select s=new Select(cat);
            s.selectByVisibleText(value);


        }
    }

    public boolean checkDuration(String durationLimit){

        int lowerLimit=Integer.parseInt(durationLimit.split("-")[0].trim());

        int upperLimit=Integer.parseInt(durationLimit.split("-")[1].split(" Hours")[0].trim());

        for(WebElement elt:elts){
            int duration=Integer.parseInt(elt.getText().split(" Hours")[0].trim());

            if(!(lowerLimit<=duration&& duration<=upperLimit)){
                return false;
            }    
        }
        return true;

    }

    public boolean checkCategory(String cat){
       String str=cat.split(" ")[0];
       for(WebElement elt:catList){
        if(!elt.getText().trim().equalsIgnoreCase(str)){
            return false;
        }
       }
       return true;

    }

    public int getResultCount(boolean clear) throws IOException{
        int count=0;
        if(clear){
        for(WebElement c:clearButton){
            c.click();
            //click(c, driver);
            pause(1000);
        }    
        for(WebElement elt:elts){
            count++;
        }
    }
    else{
        for(WebElement elt:elts){
            count++;
        }
    }
        return count;
    }

    public void selectAdventure(String adventure) throws Exception{
        adventureInput.sendKeys(adventure+ Keys.ENTER);
        //sendKeys(adventureInput,adventure+ Keys.ENTER);
        for(WebElement elt:activity){
            String str=elt.findElement(By.xpath(".//h5")).getText().trim();
           //String str=findElementWithRetry(elt,By.xpath(".//h5"),3).getText().trim();
            if(adventure.equalsIgnoreCase(str)){
               elt.click();
                // click(elt, driver);
                break;
            }
        }
        //activity.findElement(By.xpath("h5[normalize-space(text())='"+adventure+"']")).click();
       // activity.click();
        pause(2000);
        
    }

}