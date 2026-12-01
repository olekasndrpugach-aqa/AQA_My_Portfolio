package sausedemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class SauceLog {
  public WebDriver driver;
    public SauceLog(WebDriver driver) {
        this.driver = driver;
    }
    public void setLogSearch(String username,String password){
        WebElement searchLog=driver.findElement(By.id("user-name"));
        searchLog.sendKeys(username);
        WebElement searchPass= driver.findElement(By.id("password"));
        searchPass.sendKeys(password);
        WebElement buttonLogin= driver.findElement(By.id("login-button"));
        buttonLogin.click();
    }
    public String getErrorMessageUsername(){
       return driver.findElement(By.xpath("//h3[@data-test='error']")).getText();
    }
public String getErrorMessagePassword(){
        return  driver.findElement(By.xpath("//h3[@data-test='error']")).getText();
}
}

