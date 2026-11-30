package sausedemo;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Runner {
    public WebDriver driver;
    @BeforeTest
    public void beforeTest() {
    driver = new ChromeDriver();
        this.driver = driver;
    }
    @AfterTest
    public void afterTest() {
        driver.quit();
    }
    @Test
    public void testLog() {
        Operation operation = new Operation(driver);
        SausLog sauseLog = new SausLog(driver);
        operation.loadPage();
        sauseLog.SetLogSearch();
    }
}
