
package pojo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baseclass.base;



public class ProductsPage extends base {

    public ProductsPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath ="//button[text()=' Add to Cart']")
    private WebElement addToCartButton;

    public void clickAddToCart() {
        btn(addToCartButton);
    }
}
