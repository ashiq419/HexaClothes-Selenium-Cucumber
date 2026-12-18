package test;

import static org.testng.Assert.assertTrue;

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
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

public class practise2 {
	
	
	WebDriver driver;
	WebDriverWait wait;
	@BeforeMethod
	public void setup()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.get("https://automationexercise.com");
		Assert.assertTrue(driver.getTitle().contains("Automation Exercise"));
		
	}
	@Test
	public void test() throws IOException
	{
		driver.findElement(By.xpath("//a[@href='/products']")).click();
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text()='All Products']"))).isDisplayed());
		driver.findElement(By.xpath("//input[@id='search_product']")).sendKeys("Top");
		driver.findElement(By.xpath("//button[@id='submit_search']")).click();
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text()='Searched Products']"))).isDisplayed());
		
		List<WebElement> products = driver.findElements(By.xpath("//div[@class='productinfo text-center']/p"));
		int count=0;
		
		for(WebElement p:products)
		{
			System.out.println(p.getText());
			count++;
		}
		
		System.out.println("the count"+count);
	   Assert.assertTrue(count>0);
	  driver.findElement(By.xpath("//a[@href='/product_details/1']")).click();
	Assert.assertTrue(wait.until(ExpectedConditions.urlContains("product_details")));
	String text1 = driver.findElement(By.xpath("//div[@class='product-information']/h2")).getText();
	String text2 = driver.findElement(By.xpath("//div[@class='product-information']/span/span")).getText();
	
	System.out.println(text1);
	System.out.println(text2);
	
	TakesScreenshot t=(TakesScreenshot)driver;
	File src = t.getScreenshotAs(OutputType.FILE);
	File des= new File("C:\\Users\\HP\\Downloads\\hhh\\practisef\\target\\auto.png");
	FileUtils.copyFile(src, des);
	
	
	
	
	}
	@AfterMethod
	public void close()
	{
		driver.quit();
	}
	
	
}
