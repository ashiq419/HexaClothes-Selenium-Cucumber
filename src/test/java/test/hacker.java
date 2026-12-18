package test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class hacker {

	// 1.Open the url: https://practicetestautomation.com/practice-test-login/
		// 2.wait for the page title using ExpectedConditions.titleContains()
		// 3.Retrieve the page title
		// 4.wait for the header element to be present using ExpectedConditions.PresenceOfElementLocated
		// 5.Extract the header of the text using getText()
		// 6.Return pageTitle,pageHeader,headerText as List<Object>
	
	public List<Object>step1()
	{
		 WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.titleContains("Test Login | Practice Test Automation"));
		@Nullable
		String title = driver.getTitle();
		WebElement h = wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("h2")));
		String head = h.getText();
		List<Object>l= new ArrayList();
		l.add(title);
		l.add(h);
		l.add(head);
		return l;
		
	}
	//============= Task 2   —> Explicit wait========================
			// 1. Open the URL: https://practicetestautomation.com/practice-test-login/
			// 2. Wait for the username field to be visible using visibilityOfElementLocated and enter username
			// 3. Wait for the password field to be present using presenceOfElementLocated and enter password
			// 4. Wait for the submit button to be clickable and click it
			// 5. After logging in, wait for the url ExpectedConditions.urlContains  and return the current URL
	
	public String url()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username"))).sendKeys("student");
		wait.until(ExpectedConditions.presenceOfElementLocated(By.name("password"))).sendKeys("Password123");
		wait.until(ExpectedConditions.elementToBeClickable(By.id("submit"))).click();
		wait.until(ExpectedConditions.urlContains(driver.getCurrentUrl()));
		@Nullable
		String currentUrl = driver.getCurrentUrl();
		
		
		return currentUrl;
		
		
	}
	//=================/ Task 3  -  using JavaScriptExecutor======================
			// 1. Open the URL: https://practicetestautomation.com/practice-test-login/
			// 2. Use JavaScript Executor to perform the login steps:
		                //  2. a. Enter the username  using JavaScript ExecutorsendKeysUsingJavaScript() -common helper method name
		                //  2. b. Enter the password  using JavaScript Executor
		                // 2. c. Click the Login button using clickUsingJavaScript() helper method.
			// 3. After successful login, return the current URL to confirm navigation to the inventory page
	
	public String url2()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		WebElement a = driver.findElement(By.id("username"));
		WebElement b = driver.findElement(By.name("password"));
		WebElement c = driver.findElement(By.id("submit"));
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].setAttribute('value','student')",a);
		js.executeScript("arguments[0].setAttribute('value','Password123')",b);
		js.executeScript("arguments[0].click()", c);
		
		@Nullable
		String currentUrl = driver.getCurrentUrl();
		return currentUrl;
	}

	//1. Open the URL: https://practicetestautomation.com/practice-test-login/
	//2. Login to the application by entering username, password, and clicking the login button
	//3. After logging in, capture the page title and the page header text
	//4. Store the page title,page header element,header text inside a HashMap using keys like "title","headerElement","headerText"
	//5. Return the HashMap containing the stored details
	
	public HashMap<String,Object>hash()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.findElement(By.id("username")).sendKeys("student");
		driver.findElement(By.name("password")).sendKeys("Password123");
		driver.findElement(By.id("submit")).click();
		@Nullable
		String title = driver.getTitle();
		WebElement header = driver.findElement(By.tagName("h1"));
		String text = header.getText();
		HashMap m= new HashMap();
		m.put("pagetitle",title);
		m.put("pageheader", header);
		m.put("pagetext", text);
		
		
		return m;
	}
	
	public List <Object>data()
	{
		List<Object>da= new ArrayList();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");
		 List<WebElement> tr = driver.findElements(By.xpath("//table[@class='table table-striped mt-3']/tbody/tr"));
		for(WebElement t:tr)
		{
		     da.add(t.getText()) ;
		}
		
		return da;
	}
	
	
	
		

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		hacker h = new hacker();
	//System.out.println(h.step1());
	//System.out.println(h.url());
		//System.out.println(h.url2());
	//System.out.println(h.hash());
	System.out.println(h.data());
	
	}

}
