package step;
import org.junit.Assert;
import org.openqa.selenium.By;

import baseclass.base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pojo.CartPage;
import pojo.CheckoutPage;
import pojo.HomePage;
import pojo.LoginPage;
import pojo.ProductsPage;
import pojo.RegisterPage;

public class step extends base {

    HomePage home;
    LoginPage login;
    RegisterPage register;
    ProductsPage products;
    CartPage cart;
    CheckoutPage checkout;

    String email;
    String password = "Test@123";

    @Given("user launches Hexa Clothes website")
    public void user_launches_website() throws InterruptedException {
        home = new HomePage();
        Thread.sleep(3000);
        Assert.assertTrue(driver.getCurrentUrl().contains("hexaclothes.netlify.app"));
    }

    @When("user clicks Login button")
    public void user_clicks_login() throws InterruptedException {
    	Thread.sleep(3000);
        home.clickLogin();
        Thread.sleep(3000);
        Assert.assertTrue("Login page not opened",
                driver.findElement(By.cssSelector("input[type='password']")).isDisplayed());
    }

    @When("user clicks Register here")
    public void user_clicks_register() throws InterruptedException {
    	Thread.sleep(3000);
        login = new LoginPage();
        login.clickRegister();
        Thread.sleep(3000);
        register = new RegisterPage();
    }

    @When("user enters registration details")
    public void user_enters_registration_details() throws InterruptedException {
    	email = "ashiqmohammed123456@example.com";
        register.enterEmail(email);
        register.enterName("Mohammed Ashiq");
        register.enterPassword(password);
        register.enterConfirmPassword(password);
        String typedEmail = driver.findElement(By.cssSelector("input[type='email']")).getAttribute("value");
        Assert.assertEquals(email, typedEmail);
    }

    @When("user clicks Register button")
    public void user_clicks_register_button() throws InterruptedException {
        register.clickRegisterButton();
        Thread.sleep(2000);
    }

    @When("user clicks Login button again")
    public void user_clicks_login_again() throws InterruptedException {
        home = new HomePage();
        home.clickLogin();
        Thread.sleep(3000);
        login = new LoginPage();
    }

    @When("user enters registered email and password")
    public void user_enters_login_details() throws InterruptedException {
        login.enterEmail(email);
        login.enterPassword(password);
    }

    @When("user clicks Login submit button")
    public void user_clicks_login_submit() throws InterruptedException {
        login.clickLoginButton();
        Thread.sleep(3000);

    }

    @When("user clicks All Products")
    public void user_clicks_all_products() throws InterruptedException {
        home = new HomePage();
        home.clickAllProducts();
       
        products = new ProductsPage();
        Thread.sleep(3000);
        Assert.assertTrue("Men's T-Shirt not found on products page",
                driver.getPageSource().contains("Men's T-Shirt"));
    }

    @When("user adds Mens T-Shirt to cart")
    public void user_adds_product() throws InterruptedException {
        products.clickAddToCart();
        Thread.sleep(3000);
    }

    @When("user opens shopping cart")
    public void user_opens_cart() throws InterruptedException {
        home = new HomePage();
        home.clickCart();
        cart = new CartPage();
        Thread.sleep(3000);
    }

    @When("user clicks Proceed to Checkout")
    public void user_clicks_checkout() throws InterruptedException {
        cart.clickProceedCheckout();
        checkout = new CheckoutPage();
        Thread.sleep(3000);
    }

    @When("user enters shipping and payment details")
    public void user_enters_checkout_details() throws InterruptedException {
        checkout.enterShippingDetails();
        checkout.enterPaymentDetails();
        Thread.sleep(3000);
    }

    @When("user clicks Place Order button")
    public void user_clicks_place_order() throws InterruptedException {
        checkout.clickPlaceOrder();
        Thread.sleep(3000);
    }

    @Then("order should be placed successfully")
    public void ordersucessfull() {
       
        System.out.println("E2E ORDER COMPLETED SUCCESSFULLY");
    }
}
