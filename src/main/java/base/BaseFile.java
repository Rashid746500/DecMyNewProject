package base;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class BaseFile {

    public static WebDriver driver;
    public static Properties prop;

    static {
        try {
            FileInputStream file=new FileInputStream("TestData/TestData.properties");
            prop=new Properties();
            prop.load(file);

        } catch (FileNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }


    public void TakeScreenshot(){
        TakesScreenshot ts=(TakesScreenshot)driver;
        File srcFile=ts.getScreenshotAs(OutputType.FILE);

        try {
            FileUtils.copyFile(srcFile, new File ("Screenshott/"+System.currentTimeMillis()+"Automation.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void JavascriptExecutorClick(WebElement ele) {
        JavascriptExecutor js=(JavascriptExecutor)driver;
        js.executeScript("arguments[0].click()", ele );
    }

    public void ExplicityWait(WebElement ele) {
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOf(ele));
    }
    public void ExplicityWaitInt(WebElement ele, int seconds) {
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(seconds));
        wait.until(ExpectedConditions.visibilityOf(ele));
    }
    public void ExplicityWaitClick(WebElement ele, int seconds) {
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(seconds));
        wait.until(ExpectedConditions.elementToBeClickable(ele));
    }
    public void AlertPopupWait(int seconds) {
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(seconds));
        wait.until(ExpectedConditions.alertIsPresent());
    }

    public void AlertPopupAccept() {
        Alert a=driver.switchTo().alert();
        a.accept();
    }
    public void AlertPopupDismiss() {
        Alert a=driver.switchTo().alert();
        a.dismiss();
    }
    public void AlertPopupSendKey(String Text) {
        Alert a=driver.switchTo().alert();
        a.sendKeys(Text);
    }
    public void AlertPopupGetText() {
        Alert a=driver.switchTo().alert();
        a.getText();
    }

    public void SelectTypuDDIndex(WebElement ele, int index) {
        Select s=new Select(ele);
        s.selectByIndex(index);
    }
    public void SelectTypeDDValue(WebElement ele, String Value) {
        Select s=new Select(ele);
        s.selectByValue(Value);
    }
    public void SelectTypeDDText(WebElement ele, String text) {
        Select s=new Select(ele);
        s.selectByVisibleText(text);
    }
    public void MouseHover(WebElement ele) {
        Actions a=new Actions(driver);
        a.moveToElement(ele).build().perform();

    }
    public void PressEnter(WebElement ele) {
        Actions a=new Actions(driver);
        a.sendKeys(Keys.ENTER).build().perform();
    }
    public void SimpleClick(WebElement ele) {
        Actions a=new Actions(driver);
        a.click(ele).build().perform();
    }
    public void DoubleClick(WebElement ele) {
        Actions a=new Actions(driver);
        a.doubleClick(ele).build().perform();
    }

}
