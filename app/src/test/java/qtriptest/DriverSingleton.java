package qtriptest;
import java.net.MalformedURLException;
import java.net.URL;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class DriverSingleton {

    private static ThreadLocal<RemoteWebDriver> driverThreadLocal = new ThreadLocal<>();

    private DriverSingleton(){}


    public static RemoteWebDriver getDriver(String browser) throws MalformedURLException{
        
        if(driverThreadLocal.get() == null){
            switch(browser){
                case "chrome":
                    ChromeOptions cOptions = new ChromeOptions();
                    cOptions.addArguments("--no-sandbox");
                    cOptions.addArguments("--disable-gpu");
                    RemoteWebDriver chromeDriver = new RemoteWebDriver(new URL("http://localhost:8082/wd/hub"), cOptions);
                    driverThreadLocal.set(chromeDriver);
                    break;


                case "firefox":
                    FirefoxOptions fOptions = new FirefoxOptions();
                    fOptions.addArguments("--no-sandbox");
                    fOptions.addArguments("--disable-gpu");
                    RemoteWebDriver ffDriver = new RemoteWebDriver(new URL("http://localhost:8082/wd/hub"), fOptions);
                    driverThreadLocal.set(ffDriver);
                    break;
            }

            driverThreadLocal.get().manage().window().maximize();
            driverThreadLocal.get().manage().deleteAllCookies();
           
        }

        return driverThreadLocal.get();
    }
}