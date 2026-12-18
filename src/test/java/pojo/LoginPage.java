
package pojo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baseclass.base;



public class LoginPage extends base {

    public LoginPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//a[contains(text(),'Register here')]")
    private WebElement registerHere;

    @FindBy(css = "input[type='email']")
    private WebElement email;

    @FindBy(css = "input[type='password']")
    private WebElement password;

    @FindBy(xpath = "(//button[text()='Login'])[last()]")
    private WebElement loginButton;

    public void clickRegister() throws InterruptedException {
    	Thread.sleep(3000);
        btn(registerHere);
    }

    public void enterEmail(String mail) throws InterruptedException {
    	Thread.sleep(3000);
        email.clear();
        type1(email, mail);
    }

    public void enterPassword(String pass) throws InterruptedException {
    	Thread.sleep(3000);
        password.clear();
        type1(password, pass);
    }

    public void clickLoginButton() throws InterruptedException {
    	Thread.sleep(3000);
        btn(loginButton);
    }
}
