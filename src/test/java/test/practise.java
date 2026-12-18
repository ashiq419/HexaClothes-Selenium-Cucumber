
package test;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.*;

public class practise {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setup()
    {
        driver = new FirefoxDriver();

        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://automationexercise.com");

        Assert.assertTrue(
            driver.getTitle().contains("Automation Exercise")
        );
    }

    @Test
    public void test1() throws IOException
    {
        // Step 2

        driver.findElement(By.xpath("//a[@href='/products']")).click();

        Assert.assertTrue(wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[text()='All Products']")
            )).isDisplayed());

        // Step 3

        driver.findElement(By.id("search_product")).sendKeys("Top");

        driver.findElement(By.id("submit_search")).click();

        Assert.assertTrue(wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[text()='Searched Products']")
            )).isDisplayed());

        // Step 4

        int count = 0;

        List<WebElement> products = driver.findElements(
            By.xpath("//div[@class='productinfo text-center']/p")
        );

        for(WebElement p : products)
        {
            System.out.println(p.getText());
            count++;
        }

        System.out.println("Total Products: " + count);

        Assert.assertTrue(count > 0);

        // Step 5

        driver.findElement(
            By.xpath("(//a[contains(@href,'/product_details/')])[1]")
        ).click();

        wait.until(ExpectedConditions.urlContains("product_details"));

        Assert.assertTrue(
            driver.getCurrentUrl().contains("product_details")
        );

        String text1 = driver.findElement(
            By.xpath("//div[@class='product-information']/h2")
        ).getText();

        String text2 = driver.findElement(
            By.xpath("//div[@class='product-information']/span/span")
        ).getText();

        System.out.println("Product Name: " + text1);
        System.out.println("Product Price: " + text2);

        // Step 6

        TakesScreenshot t = (TakesScreenshot)driver;

        File src = t.getScreenshotAs(OutputType.FILE);

        File des = new File("screenshot.png");

        FileUtils.copyFile(src, des);

        System.out.println("Screenshot saved");
    }

    @AfterMethod
    public void close()
    {
        
            driver.quit();
        
    }
}
