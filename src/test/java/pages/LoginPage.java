package pages;

import base.BaseFile;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class LoginPage extends BaseFile {


    public void user_enter_valid_user_id() {
        WebElement IdField=driver.findElement(By.xpath("//input[@name='username']"));
                IdField.click();
                IdField.sendKeys("Admin");


    }

    public void user_enter_valid_password() {
        driver.findElement(By.xpath("//input[@type='password']")).sendKeys("admin123");

    }

    public void user_click_on_login_button() {
        driver.findElement(By.xpath("//button[@type='submit']")).click();

    }

    public void validate_user_navigate_on_home_page() {
       WebElement text= driver.findElement(By.xpath("//h6[@class='oxd-text oxd-text--h6 oxd-topbar-header-breadcrumb-module']"));

     String Value=  text.getText();
     System.out.println( "text valueeeee :"+Value);

     if(Value.equals("Dashboard")) {
         Assert.assertTrue(true);
         System.out.println("Your test is passed");

     }else {
         Assert.assertTrue(false);
         System.out.println("Your test is failed");
     }

    }

    public void user_enter_invalid_and(String id, String password) {
        WebElement IdField=driver.findElement(By.xpath("//input[@name='username']"));
        IdField.click();
        IdField.sendKeys(id);

        driver.findElement(By.xpath("//input[@type='password']")).sendKeys(password);


    }

    public void validate_display_error_massage() {
        WebElement TexValue=driver.findElement(By.xpath("//div[@class='oxd-alert-content oxd-alert-content--error']/p"));
        String text=TexValue.getText();

        if (text.equals("Invalid credentials")){
            Assert.assertTrue(true);
        }else{
            Assert.assertTrue(false);
        }

    }

}
