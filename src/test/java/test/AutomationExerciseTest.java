
package test;

import java.io.File;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.io.FileHandler;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;

public class AutomationExerciseTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://automationexercise.com");

        Assert.assertTrue(driver.getTitle().contains("Automation Exercise"));
    }

    @Test
    public void test() throws Exception {

        // Step 2: Click Products

        driver.findElement(By.xpath("//a[@href='/products']")).click();

        Assert.assertTrue(
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[text()='All Products']")
            )).isDisplayed()
        );

        // Step 3: Search Top

        driver.findElement(By.id("search_product")).sendKeys("Top");

        driver.findElement(By.id("submit_search")).click();

        Assert.assertTrue(
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[text()='Searched Products']")
            )).isDisplayed()
        );

        // Step 4: Print product names

        List<WebElement> products = driver.findElements(
            By.xpath("//div[@class='productinfo text-center']/p")
        );

        int count = 0;

        for (WebElement p : products) {
            System.out.println(p.getText());
            count++;
        }

        System.out.println("Total Products: " + count);

        Assert.assertTrue(count > 0);

        // Step 5: Click first View Product

        driver.findElement(
            By.xpath("(//a[@href='/product_details/1']")
        ).click();

        wait.until(ExpectedConditions.urlContains("product_details"));

        Assert.assertTrue(driver.getCurrentUrl().contains("product_details"));

        String name = driver.findElement(
            By.xpath("//div[@class='product-information']/h2")
        ).getText();

        String price = driver.findElement(
            By.xpath("//div[@class='product-information']/span/span")
        ).getText();

        System.out.println("Product Name: " + name);
        System.out.println("Product Price: " + price);

        // Step 6: Screenshot

        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        FileHandler.copy(src, new File("screenshot.png"));

        System.out.println("Screenshot taken");
    }

    @AfterMethod
    public void close() {

        driver.quit();
    }
}
