package sausedemo;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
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
    public void testVLlog() {
        Operation operation = new Operation(driver);
        SauceLog sauceLog = new SauceLog(driver);
        operation.loadPage();
        sauceLog.setLogSearch("standard_user","secret_sauce");
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html", "Login error ");
        System.out.println("Login Sucsesfully");
    }
    @Test
    public void testNonVLlogUS() {
        Operation operation = new Operation(driver);
        SauceLog sauceLog = new SauceLog(driver);
        operation.loadPage();
        sauceLog.setLogSearch("","secret_sauce");
 Assert.assertEquals(sauceLog.getErrorMessageUsername(),"Epic sadface: Username is required","Invalid error message");
        System.out.println("The username field is empty");
    }
    @Test
public void testNonVLlogPS(){
        Operation operation = new Operation(driver);
        SauceLog sauceLog = new SauceLog(driver);
        operation.loadPage();
        sauceLog.setLogSearch("standard_user","");
        Assert.assertEquals(sauceLog.getErrorMessagePassword(),"Epic sadface: Password is required","Invalid error message");
        System.out.println("The password field is empty");
    }
@Test
public void testAddToCart(){
    Operation operation = new Operation(driver);
    SauceLog sauceLog = new SauceLog(driver);
    InventoryPage inventoryPage=new InventoryPage(driver);
    operation.loadPage();
    sauceLog.setLogSearch("standard_user","secret_sauce");
    Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html", "Login error ");

}
}