package sausedemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Operation {
    public WebDriver driver;
    public Operation (WebDriver driver){
        this.driver=driver;
    }

    public void loadPage(){
        driver.manage().window();
        driver.get("https://www.saucedemo.com/");
    }
}
