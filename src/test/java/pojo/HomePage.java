
package pojo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baseclass.base;


public class HomePage extends base {

    public HomePage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//button[text()='Login']")
    private WebElement loginButton;

    @FindBy(xpath = "//a[text()='All Products']")
    private WebElement allProducts;

    @FindBy(css = "a[href='/cart']")
    private WebElement cartIcon;

    public void clickLogin() {
        btn(loginButton);
    }

    public void clickAllProducts() {
        btn(allProducts);
    }

    public void clickCart() {
        btn(cartIcon);
    }

}
