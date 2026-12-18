
package pojo;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baseclass.base;


public class RegisterPage extends base {

    public RegisterPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "input[type='email']")
    private WebElement email;

    @FindBy(css = "input[placeholder='Enter your name']")
    private WebElement name;

    @FindBy(css = "input[type='password']")
    private List<WebElement> passwordFields;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement registerButton;

    public void enterEmail(String mail) throws InterruptedException {
    	Thread.sleep(3000);
        type1(email, mail);
    }

    public void enterName(String username) throws InterruptedException {
    	Thread.sleep(3000);
        type1(name, username);
    }

    public void enterPassword(String pass) throws InterruptedException {
    	Thread.sleep(3000);
        type1(passwordFields.get(0), pass);
    }

    public void enterConfirmPassword(String pass) throws InterruptedException {
    	Thread.sleep(3000);
        type1(passwordFields.get(1), pass);
    }

    public void clickRegisterButton() throws InterruptedException {
    	Thread.sleep(3000);
        btn(registerButton);
    }
}
