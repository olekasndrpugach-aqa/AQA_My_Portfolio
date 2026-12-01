package sausedemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class InventoryPage {
    public WebDriver driver;

    public InventoryPage(WebDriver driver){
        this.driver=driver;
    }
    public void addCart(){
        WebElement addCart = driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));
        addCart.click();
    }
    public String getCartBadgeText(){
        return driver.findElement(By.className("shopping_cart_link")).getText();
    }
}
