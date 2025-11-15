package ecommerce.Tests;

import ecommerce.TestsComponents.Retry;
import ecommerce.pageOjects.*;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Assert;
import org.openqa.selenium.WebElement;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LoginTest extends BaseTest {

@Test(dataProvider="getData", retryAnalyzer = Retry.class)
@Parameters({"Environment" })
    public void submitOrder(String email,String password, String productName) throws IOException, InterruptedException {

//        String productName = "ZARA COAT 3";

        ProductCatelogue productCatelogue = landingPage.loginApplication(email, password);

        List<WebElement> products = productCatelogue.getProductList();


        productCatelogue.addProductToCart(productName);


        CartPage cartpage = productCatelogue.goTOCartPage();

        Boolean match = cartpage.VerifyProductDisplay(productName);
        Assert.assertTrue(match);

        CheckoutPage checkoutPage = cartpage.goToCheckout();
        checkoutPage.selectCountry("India");
        ConfirmationPage confirmationPage = checkoutPage.submitOrder();

        String confirmMessage = confirmationPage.getConfirmationMessage();
        Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));

    }

    @DataProvider
    public Object[][] getData(){
        Map<String, Integer> map = new HashMap<>();
    return new Object[][] {{"smrtsneha@gmail.com", "Bnym2615","ZARA COAT 3"},{"smrtsneha@gmail.com", "Bnym2615","ZARA COAT 3"}};
    }




}
