package ecommerce.pageOjects.utilities;

import ecommerce.pageOjects.CartPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AbstractComponents {

    WebDriver driver;
    public AbstractComponents(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath ="//*[@routerlink='/dashboard/cart']")
     WebElement AddToCart;

    public void waitForElementToAppear(By FindBy){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(FindBy));

    }

    public void waitForElementToDisappear(WebElement ele) throws InterruptedException
    {
        Thread.sleep(1000);
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
//		wait.until(ExpectedConditions.invisibilityOf(ele));

    }

    public CartPage goTOCartPage(){
        AddToCart.click();
        CartPage cartpage = new CartPage(driver);
        return cartpage;
    }


}
