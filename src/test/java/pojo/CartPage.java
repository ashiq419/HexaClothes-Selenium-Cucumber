
package pojo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baseclass.base;

public class CartPage extends base {

    public CartPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath ="//button[text()='Proceed to Checkout']")
    private WebElement proceedCheckout;

    public void clickProceedCheckout() {
        btn(proceedCheckout);
    }
}
