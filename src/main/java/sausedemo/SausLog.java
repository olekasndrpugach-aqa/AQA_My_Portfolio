package sausedemo;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


public class SausLog {
  public WebDriver driver;
    public SausLog (WebDriver driver) {
        this.driver = driver;
    }
    public void setLogSearch(){
        WebElement searchLog=driver.findElement(By.id("user-name"));
        searchLog.sendKeys("standard_user");
        WebElement searchPass= driver.findElement(By.id("password"));
        searchPass.sendKeys("secret_sauce");
        WebElement buttonLogin= driver.findElement(By.id("login-button"));
        buttonLogin.click();
        System.out.println("Log In Successfully");
    }

}

