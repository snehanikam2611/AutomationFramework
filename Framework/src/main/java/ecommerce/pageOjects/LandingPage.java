package ecommerce.pageOjects;

import ecommerce.pageOjects.utilities.AbstractComponents;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LandingPage extends AbstractComponents {

    WebDriver driver;

    public LandingPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver,this);

    }
    @FindBy(id="userEmail")
    WebElement userEmail;

    @FindBy(id="userPassword")
    WebElement userPassword;

    @FindBy(name="login")
    WebElement login;

    public  ProductCatelogue loginApplication(String email, String password){

        userEmail.sendKeys(email);
        userPassword.sendKeys(password);
        login.click();
        return new ProductCatelogue(driver);
    }

    public void goTo(){

        driver.get("https://rahulshettyacademy.com/client/");


    }

}
