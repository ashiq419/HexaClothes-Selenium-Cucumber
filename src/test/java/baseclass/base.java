package baseclass;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class base {

	public static WebDriver driver;

	public void launch() {
		driver = new ChromeDriver();
	}

	public void max() {
		driver.manage().window().maximize();
	}

	public void implicitWait() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}

	public void url(String url) {
		driver.get(url);
	}

	public void waitVisible(WebElement e) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(e));
	}

	public void waitClickable(WebElement e) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(e));
	}

	public void type1(WebElement e, String s) {
		waitVisible(e);
		e.sendKeys(s);
	}

	public void type2(WebElement e, String s) {
		waitVisible(e);
		e.sendKeys(s);
	}

	public void btn(WebElement e) {
		waitClickable(e);
		e.click();
	}

	public void quit() {
		driver.quit();
	}

}
