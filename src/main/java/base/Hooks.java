package base;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.github.bonigarcia.wdm.managers.EdgeDriverManager;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;

public class Hooks extends BaseFile {

    @Before
    public void LaunchUrl() {
        String BrowserName=	prop.getProperty("browser");

        if(BrowserName.equals("chrome")) {
            WebDriverManager.chromedriver().setup();
            ChromeOptions option=new ChromeOptions();
            option.addArguments("--incognito");
            driver=new ChromeDriver(option);
        }else if(BrowserName.equals("Firefox")) {
            WebDriverManager.firefoxdriver().setup();
            FirefoxOptions option=new FirefoxOptions();
            option.addArguments("--incognito");
            driver=new FirefoxDriver(option);

        }else if(BrowserName.equals("Edge")) {
            EdgeDriverManager.edgedriver().setup();
            EdgeOptions option=new EdgeOptions();
            option.addArguments("--incognito");
            driver=new EdgeDriver(option);

        }
        driver.get(prop.getProperty("url"));
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(16));

    }
    @After
    public void tearDown(Scenario s){
        if(s.isFailed()){
            TakeScreenshot();
        }
        driver.quit();
    }

}
