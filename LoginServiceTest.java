package web.service;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginServiceTest {

    private WebDriver driver;

    @Before
    public void setUp() {
        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\sramn\\OneDrive\\Desktop\\chromedriver.exe");
        driver = new ChromeDriver();
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private void openLoginPage() {
        driver.navigate().to(
                "file:///C:/Users/sramn/OneDrive/Desktop/SIT333Sqltytest/7.1P-resources/pages/login.html");
    }

    private void performLogin(String username, String password, String dob) {
        WebElement ele = driver.findElement(By.id("username"));
        ele.clear();
        ele.sendKeys(username);

        ele = driver.findElement(By.id("passwd"));
        ele.clear();
        ele.sendKeys(password);

        WebElement dobElement = driver.findElement(By.id("dob"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].value = arguments[1];", dobElement, dob);

        ele = driver.findElement(By.cssSelector("[type=submit]"));
        ele.click();

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void testLoginSuccess() {
        openLoginPage();
        performLogin("ahsan", "ahsan_pass", "1990-01-01");
        Assert.assertEquals("success", driver.getTitle().trim().toLowerCase());
    }

    @Test
    public void testLoginFailWrongUsername() {
        openLoginPage();
        performLogin("wronguser", "ahsan_pass", "1990-01-01");
        Assert.assertEquals("fail", driver.getTitle().trim().toLowerCase());
    }
}