
package pojo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import baseclass.base;

public class CheckoutPage extends base {

    public CheckoutPage() {
        PageFactory.initElements(driver, this);
    }
    @FindBy(css = "input[placeholder='First Name']")
    private WebElement firstName;

    @FindBy(css = "input[placeholder='Last Name']")
    private WebElement lastName;

    @FindBy(css = "input[placeholder='Email Address']")
    private WebElement email;

    @FindBy(css = "input[placeholder='Address']")
    private WebElement address;

    @FindBy(css = "input[placeholder='City']")
    private WebElement city;

    @FindBy(css = "input[placeholder='Postal Code']")
    private WebElement postalCode;

    @FindBy(tagName = "select")
    private WebElement country;


    @FindBy(css = "input[placeholder='Card Number']")
    private WebElement cardNumber;

    @FindBy(css = "input[placeholder='Cardholder Name']")
    private WebElement cardholderName;

    @FindBy(css = "input[placeholder='MM/YY']")
    private WebElement expiryDate;

    @FindBy(css = "input[placeholder='CVC']")
    private WebElement cvc;

    @FindBy(xpath = "//button[text()='Place Order']")
    private WebElement placeOrderButton;

    public void enterShippingDetails() throws InterruptedException {
    	Thread.sleep(3000);
        type1(firstName, "Mohammed");
        Thread.sleep(3000);
        type1(lastName, "Ashiq");
        Thread.sleep(3000);
        type1(email, "ashiq123456@example.com");
        Thread.sleep(3000);
        type1(address, "123 Street");
        Thread.sleep(3000);
        type1(city, "Chennai");
        Thread.sleep(3000);
        type1(postalCode, "600001");
        waitVisible(country);
        Select select = new Select(country);
        Thread.sleep(3000);
        select.selectByVisibleText("Canada");
    }
   
    public void enterPaymentDetails() throws InterruptedException {
    	Thread.sleep(3000);
        type1(cardNumber, "123456789");
        Thread.sleep(3000);
        type1(cardholderName, "Mohammed Ashiq");
        Thread.sleep(3000);
        type1(expiryDate, "12/30");
        Thread.sleep(3000);
        type1(cvc, "123");
    }
    
    public void clickPlaceOrder() throws InterruptedException {
    	Thread.sleep(3000);
        btn(placeOrderButton);
    }

    
   
}
