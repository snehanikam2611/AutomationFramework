package ecommerce.stepDefinition;

import ecommerce.Tests.BaseTest;
import ecommerce.pageOjects.*;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.testng.Assert;

import java.io.IOException;

public class StepDefinitionImpl extends BaseTest {

public LandingPage landingPage;
    public ProductCatelogue productCatelogue;
    public  CartPage cartpage;

    ConfirmationPage confirmationPage;
    @Given("User is on Ecommerce page")
    public void  User_is_on_Ecommerce_page() throws IOException {
        landingPage = launchApplication();
    }


    @Given("^User logged in with username (.+) and password (.+)$")
    public void User_logged_in_with_username_and_password(String username,String password){
        productCatelogue=  landingPage.loginApplication(username, password);

    }


    @When("^User adds product (.+) to the cart$")
    public void User_adds_product_to_the_cart(String productName) throws InterruptedException {
        productCatelogue.addProductToCart(productName);

    }

    @When("^Checkout (.+) and submit order$")
    public void Checkout_and_submit_order(String productName){
        cartpage = productCatelogue.goTOCartPage();
        Boolean match = cartpage.VerifyProductDisplay(productName);
        Assert.assertTrue(match);
        CheckoutPage checkoutPage = cartpage.goToCheckout();
        checkoutPage.selectCountry("India");
         confirmationPage = checkoutPage.submitOrder();
    }

    @Then("{string} message should be displayed on confirmation page")
    public void message_should_be_displayed_on_confirmation_page(String message){
        String confirmMessage = confirmationPage.getConfirmationMessage();
        Assert.assertTrue(confirmMessage.equalsIgnoreCase(message));
    }

}
