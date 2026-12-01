package sausedemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class Operation {
    public WebDriver driver;
    public Operation (WebDriver driver){
        this.driver=driver;
    }

    public void loadPage(){
        driver.manage();
        driver.get("https://www.saucedemo.com/");
    }
public void addToCart(){
   WebElement addCart=driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));
        addCart.click();
}
}
