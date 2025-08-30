package tutorials.ninja.register;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TC_RF_001 {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://tutorialsninja.com/demo/");
    }

    @Test
    public void registerAccountTest() {
        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.linkText("Register")).click();
        driver.findElement(By.id("input-firstname")).sendKeys("Chaitanya");
        driver.findElement(By.id("input-lastname")).sendKeys("Tribhuwan");
        driver.findElement(By.id("input-email")).sendKeys("chaitanya.tribhuwan0@gmail.com");
        driver.findElement(By.id("input-telephone")).sendKeys("7558380856");
        driver.findElement(By.id("input-password")).sendKeys("Chaitanya@100");
        driver.findElement(By.id("input-confirm")).sendKeys("Chaitanya@100");

        driver.findElement(By.cssSelector("input[name='newsletter'][value='1']")).click();
        driver.findElement(By.name("agree")).click();
        driver.findElement(By.xpath("//input[@value='Continue']")).click();

        WebElement confirmationMessage = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Your Account Has Been Created!']"))
        );

        Assert.assertTrue(confirmationMessage.isDisplayed(), "❌ Test Failed: Confirmation message not visible.");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
