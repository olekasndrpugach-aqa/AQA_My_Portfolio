package sausedemo;

import org.openqa.selenium.WebDriver;


public class Operation {
    public WebDriver driver;
    public Operation (WebDriver driver){
        this.driver=driver;
    }

    public void loadPage(){
        driver.manage();
        driver.get("https://www.saucedemo.com/");
    }
}
